package com.yurii.pavlenko.app;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Application for filtering significant water bodies and formatting them for the map using Streams.
 */
public class CartographyApp {

    public static void main(String[] args) {
        List<String> waterBodies = List.of("river", "sea", "lake", "stream", "pond");

        // Processing geographical names through a functional pipeline
        List<String> significantWaters = waterBodies.stream()
                .filter(name -> name.length() > 4)
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("=== Great Waters Expedition Map ===");
        System.out.println("Original Data: " + waterBodies);
        System.out.println("Significant Water Bodies (Filtered & Standardized): " + significantWaters);
    }
}