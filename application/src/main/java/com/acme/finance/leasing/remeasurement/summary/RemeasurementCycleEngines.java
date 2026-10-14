package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementCycleEngines {
    private RemeasurementCycleEngines() {}

    public static RemeasurementCycleEngine defaultRemeasurementCycleEngine() {
        return new RemeasurementCycleEngine(
                new ArrayList<>(List.of(
                        new TieredRemeasurementCycleAdjuster(
                                new ArrayList<>(List.of(778.0, 1153.0, 3125.0)),
                                new ArrayList<>(List.of(0.95, 0.88, 0.84))),
                        new SourceRemeasurementCycleAdjuster(new HashMap<>(Map.of("east", 0.99, "west", 1.07))),
                        new CapRemeasurementCycleAdjuster(22590.0),
                        new MinimumRemeasurementCycleAdjuster(21.8))),
                new ArrayList<>(),
                4.9,
                77341.4);
    }
}
