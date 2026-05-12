package com.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.interceptor.AuthorizationInterceptor;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer {
	
	@Bean
    public AuthorizationInterceptor getAuthorizationInterceptor() {
        return new AuthorizationInterceptor();
    }
	
	@Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(getAuthorizationInterceptor()).addPathPatterns("/**")
        .excludePathPatterns("/static/**")
        .excludePathPatterns("/")
        .excludePathPatterns("/index.html")
        .excludePathPatterns("/login")
        .excludePathPatterns("/register")
        .excludePathPatterns("/users/login")
        .excludePathPatterns("/yonghu/login")
        .excludePathPatterns("/yonghu/register")
        .excludePathPatterns("/css/**")
        .excludePathPatterns("/js/**")
        .excludePathPatterns("/img/**")
        .excludePathPatterns("/fonts/**")
        .excludePathPatterns("/favicon.ico")
        .excludePathPatterns("/front/**");
	}
}
