package com.ubs.service;

import org.springframework.stereotype.Service;
import java.nio.file.*;
import java.io.IOException;

@Service
public class JsonDatabaseService {

    private static final String DB_FILE = "databases.json";

    public String readData() {
        try {
            return Files.readString(Path.of(DB_FILE));
        } catch (IOException e) {
            return "{}"; // return empty JSON if not found
        }
    }

    public void writeData(String json) {
        try {
            Files.writeString(Path.of(DB_FILE), json);
        } catch (IOException e) {
            throw new RuntimeException("Error writing DB file", e);
        }
    }
}
