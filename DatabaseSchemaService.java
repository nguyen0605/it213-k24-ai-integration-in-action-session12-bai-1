package com.rikkeiexpress.mcp.service;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DatabaseSchemaService {

    public String getSchemaSummary() {
        // Simulating schema fetch for local development context
        return """
               Schema Summary (rikkei_dev):
               - Table: users (id SERIAL, email VARCHAR(255), password_hash VARCHAR(255))
               - Table: delivery_orders (order_id VARCHAR(50), driver_id VARCHAR(50), status VARCHAR(20))
               - Table: shipments (shipment_id VARCHAR(50), source_city VARCHAR(100), dest_city VARCHAR(100))
               """;
    }

    public String generateSafeQuery(String prompt) {
        if (prompt.toLowerCase().contains("delete") || prompt.toLowerCase().contains("drop")) {
            return "ERROR: Mutation queries are strictly forbidden in this IDE helper tooling context.";
        }
        return "SELECT * FROM delivery_orders WHERE status = 'PENDING' LIMIT 10;";
    }
}