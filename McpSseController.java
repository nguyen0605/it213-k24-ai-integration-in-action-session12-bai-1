package com.rikkeiexpress.mcp.controller;

import com.rikkeiexpress.mcp.service.GpsTrackerService;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.UUID;

@RestController
@RequestMapping("/api/mcp/sse")
public class McpSseController {

    private final GpsTrackerService gpsTrackerService;

    public McpSseController(GpsTrackerService gpsTrackerService) {
        this.gpsTrackerService = gpsTrackerService;
    }

    @GetMapping(value = "/tracking/{vehicleId}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> streamGpsData(@PathVariable String vehicleId) {
        return Flux.interval(Duration.ofSeconds(3))
                .map(sequence -> ServerSentEvent.<String>builder()
                        .id(UUID.randomUUID().toString())
                        .event("gps-update")
                        .data("Vehicle ID: " + vehicleId + " - Location: " + gpsTrackerService.getVehicleLocation(vehicleId))
                        .build());
    }

    @PostMapping("/update-location")
    public String updateLocation(@RequestParam String vehicleId, @RequestParam String coordinates) {
        gpsTrackerService.updateLocation(vehicleId, coordinates);
        return "Location updated successfully for vehicle " + vehicleId;
    } 
}