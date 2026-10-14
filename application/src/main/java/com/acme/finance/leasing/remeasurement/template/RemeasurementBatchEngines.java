package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementBatchEngines {
    private RemeasurementBatchEngines() {}

    public static RemeasurementBatchEngine defaultRemeasurementBatchEngine() {
        return new RemeasurementBatchEngine(
                new ArrayList<>(List.of(
                        new PercentRemeasurementBatchAdjuster(23.3),
                        new CapRemeasurementBatchAdjuster(39253.0),
                        new NameRemeasurementBatchAdjuster(new HashMap<>(Map.of("online", 0.7, "north", 0.97))),
                        new RemeasurementBatchScoreOffsetAdjuster(1.68))),
                new ArrayList<>(),
                2.9,
                39397.1);
    }
}
