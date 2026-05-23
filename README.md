# Great Waters Expedition: Stream Pipeline Filtering (JavaBasics_Task_498_V0.1)

## 📖 Description
Cartographic data processing requires filtering out minor geographical features to focus on high-significance landmarks. This project demonstrates a multi-stage **Java Stream API** pipeline that refines a list of water bodies. By chaining the `.filter()` operation to isolate names longer than 4 characters and the `.map()` operation to standardize them to uppercase, we process data efficiently in a functional style. The final structured elements are collected into a completely new list, preserving the immutability of the source dataset.

## 📋 Requirements Compliance
- **Length Filtering**: Applied a lambda predicate within `.filter()` to retain only strings with a length greater than 4.
- **Case Transformation**: Used `.map(String : : toUpperCase)` to convert matching names into uppercase layout.
- **Collection Aggregation**: Gathered the final processed string elements into a brand-new list using `Collectors.toList()`.

## 🚀 Architectural Stack
- Java 17+ (Stream API, Collectors, Method References)

## 🏗️ Implementation Details
- **CartographyApp**: The main execution module that handles the geographical data refinement pipeline.

## 📋 Expected result
```text
=== Great Waters Expedition Map ===
Original Data: [river, sea, lake, stream, pond]
Significant Water Bodies (Filtered & Standardized): [RIVER, STREAM]
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_498/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── CartographyApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.List;
import java.util.stream.Collectors;

public class CartographyApp {

    public static void main(String[] args) {
        List<String> waterBodies = List.of("river", "sea", "lake", "stream", "pond");

        List<String> significantWaters = waterBodies.stream()
                .filter(name -> name.length() > 4)
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("=== Great Waters Expedition Map ===");
        System.out.println("Original Data: " + waterBodies);
        System.out.println("Significant Water Bodies (Filtered & Standardized): " + significantWaters);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
