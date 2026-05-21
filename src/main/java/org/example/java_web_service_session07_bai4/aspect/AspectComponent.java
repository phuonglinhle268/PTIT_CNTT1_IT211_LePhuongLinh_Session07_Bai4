package org.example.java_web_service_session07_bai4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AspectComponent {

    @AfterThrowing(pointcut = "execution(* org.example.java_web_service_session07_bai4.service.*.*(..))",
            throwing = "ex")
    public void logServiceError(JoinPoint joinPoint, Throwable ex
    ) {
        System.out.println("Method lỗi: " + joinPoint.getSignature().getName());

        System.out.println("Exception: " + ex.getClass().getSimpleName());

        System.out.println(ex.getMessage());
    }
}
