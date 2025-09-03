package com.ubs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ai.tool.annotation.Tool;

@Service
public class MCPServerJsonServiceClient {

    @Autowired
    private JsonDatabaseService jsonDatabaseService;

    @Tool(description = "Read data from JSON DB")
    public String readDb() {
        return jsonDatabaseService.readData();
    }

    @Tool(description = "Write data to JSON DB")
    public String writeDb(String json) {
        jsonDatabaseService.writeData(json);
        return "OK";
    }
}
