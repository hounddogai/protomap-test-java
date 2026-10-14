package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementTargetEngines {
    private RemeasurementTargetEngines() {}

    public static RemeasurementTargetEngine defaultRemeasurementTargetEngine() {
        return new RemeasurementTargetEngine(
                new ArrayList<>(List.of(
                        new MinimumRemeasurementTargetAdjuster(24.4),
                        new CapRemeasurementTargetAdjuster(18301.0),
                        new PercentRemeasurementTargetAdjuster(4.7))),
                new ArrayList<>(),
                3.2,
                8643.0);
    }
}
