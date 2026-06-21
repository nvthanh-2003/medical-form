package com.codegym.medicalform.configuration;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class<?>[]{};
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        // Trỏ tới file cấu hình Spring MVC bên dưới
        return new Class<?>[]{AppConfiguration.class};
    }

    @Override
    protected String[] getServletMappings() {
        // Đón nhận và xử lý tất cả các request gửi tới ứng dụng
        return new String[]{"/"};
    }
}