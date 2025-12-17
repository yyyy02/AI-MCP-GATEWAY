package com.team12;


import com.team12.service.TestService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);

        System.out.println("Hello world!");
    }

    @Bean
    public ToolCallbackProvider testTools(TestService testService){
        return MethodToolCallbackProvider.builder().toolObjects(testService).build();
    }
}