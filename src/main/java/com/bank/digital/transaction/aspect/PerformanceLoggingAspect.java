package com.bank.digital.transaction.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceLoggingAspect {

    @Around("execution(* com.bank.digital.transaction.service..*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.nanoTime();

        try {
            return joinPoint.proceed();
        } finally {
            long endTime = System.nanoTime();
            long durationInMs = (endTime - startTime) / 1_000_000;

            MethodSignature signature = (MethodSignature) joinPoint.getSignature();

            String className = signature.getDeclaringType().getSimpleName();
            String methodName = signature.getName();

            System.out.println(
                    "LOG: " + className + "." + methodName
                            + " chạy trong " + durationInMs + "ms"
            );
        }
    }
}