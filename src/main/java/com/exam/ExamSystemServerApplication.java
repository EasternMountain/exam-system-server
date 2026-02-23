package com.exam;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.exam.mapper")  // 扫描指定包下的MyBatis Mapper接口，自动注册为Spring Bean
public class ExamSystemServerApplication {
    public static void main(String[] args) {
        // 启动Spring Boot应用，返回ApplicationContext应用上下文
        SpringApplication.run(ExamSystemServerApplication.class, args);
        
        // 输出启动成功信息到控制台
        //System.out.println("=================================");
        //System.out.println("🎓 智能学习平台启动成功！");
        //System.out.println("📖 访问地址：http://localhost:8080");
        //System.out.println("💡 技术栈：Spring Boot + MyBatis Plus + MySQL");
        //System.out.println("=================================");
    }
} 