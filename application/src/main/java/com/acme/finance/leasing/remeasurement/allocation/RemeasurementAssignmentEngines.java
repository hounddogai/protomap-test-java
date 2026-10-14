package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementAssignmentEngines {
    private RemeasurementAssignmentEngines() {}

    public static RemeasurementAssignmentEngine defaultRemeasurementAssignmentEngine() {
        return new RemeasurementAssignmentEngine(
                new ArrayList<>(List.of(
                        new CapRemeasurementAssignmentAdjuster(17723.0),
                        new MinimumRemeasurementAssignmentAdjuster(23.6),
                        new PercentRemeasurementAssignmentAdjuster(-8.8),
                        new RoundingRemeasurementAssignmentAdjuster(0.5))),
                new ArrayList<>(),
                1.8,
                86115.7);
    }
}
