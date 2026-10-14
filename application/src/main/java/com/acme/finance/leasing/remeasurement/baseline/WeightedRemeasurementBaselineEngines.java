package com.acme.finance.leasing.remeasurement.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedRemeasurementBaselineEngines {
    private WeightedRemeasurementBaselineEngines() {}

    public static WeightedRemeasurementBaselineEngine defaultWeightedRemeasurementBaselineEngine() {
        return new WeightedRemeasurementBaselineEngine(
                new ArrayList<>(List.of(
                        new CapWeightedRemeasurementBaselineAdjuster(1987.0),
                        new CategoryWeightedRemeasurementBaselineAdjuster(
                                new HashMap<>(Map.of("south", 1.01, "east", 0.92, "online", 1.19))),
                        new RoundingWeightedRemeasurementBaselineAdjuster(0.1))),
                new ArrayList<>(),
                1.7,
                17933.4);
    }
}
