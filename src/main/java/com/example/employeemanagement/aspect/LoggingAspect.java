package com.example.employeemanagement.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.example.employeemanagement.controller..*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        logger.info("Controller method called: {}", joinPoint.getSignature().toShortString());
    }

    @AfterReturning(
            pointcut = "execution(* com.example.employeemanagement.service..*(..))",
            returning = "result"
    )
    public void logAfterServiceMethod(JoinPoint joinPoint, Object result) {
        logger.info("Service method returned: {} with result: {}",
                joinPoint.getSignature().toShortString(), result);
    }

    @Around("execution(* com.example.employeemanagement.controller..*(..))")
    public Object logControllerExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        try {
            return proceedingJoinPoint.proceed();
        } finally {
            long endTime = System.currentTimeMillis();
            logger.info("Controller method {} executed in {} ms",
                    proceedingJoinPoint.getSignature().toShortString(),
                    endTime - startTime);
        }
    }
}
