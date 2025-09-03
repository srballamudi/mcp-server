package com.ubs.config;

import com.ubs.service.MCPServerJsonServiceClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpServerConfiguration {

    @Bean
    public ToolCallbackProvider jsonTools(MCPServerJsonServiceClient jsonServiceClient) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(jsonServiceClient)
                .build();
    }
}
