package com.btth5.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class SystemMonitorAspect {

    @AfterThrowing(
            pointcut = "execution(* com.btth5.service..*(..))",
            throwing = "ex"
    )
    public void logSystemError(
            JoinPoint joinPoint,
            Exception ex
    ) {

        String className =
                joinPoint.getSignature()
                        .getDeclaringTypeName();

        String methodName =
                joinPoint.getSignature()
                        .getName();

        String requestId = MDC.get("requestId");

        log.error(
                "[{}] - [{}.{}] - Error: {}",
                requestId,
                className,
                methodName,
                ex.getMessage()
        );
    }
}
