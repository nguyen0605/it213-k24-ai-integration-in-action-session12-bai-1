package com.rikkeiexpress.mcp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
public class LogTestService {

    @Value("${mcp.local.test-reports-dir}")
    private String reportsDirectory;

    public String readLogFile(String fileName) throws IOException {
        File file = new File(reportsDirectory, fileName);
        if (!file.exists()) {
            return "ERROR: File not found in report directory: " + fileName;
        }
        return Files.readString(Paths.get(file.getAbsolutePath()));
    }

    public void writeLogFile(String fileName, String content) throws IOException {
        File dir = new File(reportsDirectory);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dir, fileName);
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(content);
        }
    }
}