package com.acme.finance.fpna.driver.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverBatchEngines {
    private DriverBatchEngines() {}

    public static DriverBatchEngine defaultDriverBatchEngine() {
        return new DriverBatchEngine(
                new ArrayList<>(List.of(
                        new UnitDriverBatchAdjuster(new HashMap<>(Map.of("north", 1.26, "retail", 1.27, "east", 1.2))),
                        new MinimumDriverBatchAdjuster(44.4),
                        new RoundingDriverBatchAdjuster(0.5),
                        new PercentDriverBatchAdjuster(-8.8))),
                new ArrayList<>(),
                3.6,
                81826.2);
    }
}
