package com.rikkeiexpress.mcp.controller;

import com.rikkeiexpress.mcp.service.DatabaseSchemaService;
import com.rikkeiexpress.mcp.service.LogTestService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;

@Component
public class McpStdioRunner implements CommandLineRunner {

    private final DatabaseSchemaService databaseSchemaService;
    private final LogTestService logTestService;

    public McpStdioRunner(DatabaseSchemaService databaseSchemaService, LogTestService logTestService) {
        this.databaseSchemaService = databaseSchemaService;
        this.logTestService = logTestService;
    }

    @Override
    public void run(String... args) throws Exception {
        // Check if application is executed in non-interactive/web-only mode
        if (System.getProperty("mcp.mode") == null || !System.getProperty("mcp.mode").equalsIgnoreCase("stdio")) {
            return;
        }

        System.out.println("MCP Stdio Server Started Successfully. Ready for JSON-RPC 2.0 messages via stdin...");
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("quit")) {
                    break;
                }
                
                // Mocking standard input parsing for JSON-RPC MCP interaction
                if (line.contains("getSchemaSummary")) {
                    System.out.println("RESULT: " + databaseSchemaService.getSchemaSummary());
                } else if (line.contains("generateSafeQuery")) {
                    System.out.println("RESULT: " + databaseSchemaService.generateSafeQuery(line));
                } else if (line.contains("readLogFile")) {
                    System.out.println("RESULT: " + logTestService.readLogFile("latest-report.log"));
                } else {
                    System.out.println("ERROR: Unknown or unsupported JSON-RPC request for local scope.");
                }
                System.out.flush();
            }
        } catch (Exception e) {
            System.err.println("Error reading standard input: " + e.getMessage());
        }
    }
}