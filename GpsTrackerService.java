package com.rikkeiexpress.mcp.service;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class GpsTrackerService {
    
    private final Map<String, String> vehiclePositions = new ConcurrentHashMap<>();

    public GpsTrackerService() {
        vehiclePositions.put("VEHICLE-001", "10.762622, 106.660172 (District 10, HCMC)");
        vehiclePositions.put("VEHICLE-002", "21.028511, 105.804817 (Cau Giay, Hanoi)");
    }

    public String getVehicleLocation(String vehicleId) {
        return vehiclePositions.getOrDefault(vehicleId, "Vehicle " + vehicleId + " offline or untrackable.");
    }

    public void updateLocation(String vehicleId, String coordinates) {
        vehiclePositions.put(vehicleId, coordinates);
    }
}