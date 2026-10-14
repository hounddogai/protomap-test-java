package com.acme.finance.leasing.remeasurement.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementMetricEngines {
    private RemeasurementMetricEngines() {}

    public static RemeasurementMetricEngine defaultRemeasurementMetricEngine() {
        return new RemeasurementMetricEngine(
                new ArrayList<>(List.of(
                        new RoundingRemeasurementMetricAdjuster(1.0),
                        new MinimumRemeasurementMetricAdjuster(21.8),
                        new CountryRemeasurementMetricAdjuster(new HashMap<>(Map.of("east", 0.72, "north", 1.3))),
                        new CapRemeasurementMetricAdjuster(42045.0))),
                new ArrayList<>(),
                0.3,
                43569.8);
    }
}
