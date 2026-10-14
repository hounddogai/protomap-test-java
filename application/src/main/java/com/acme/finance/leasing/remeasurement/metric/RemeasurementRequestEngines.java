package com.acme.finance.leasing.remeasurement.metric;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementRequestEngines {
    private RemeasurementRequestEngines() {}

    public static RemeasurementRequestEngine defaultRemeasurementRequestEngine() {
        return new RemeasurementRequestEngine(
                new ArrayList<>(List.of(
                        new TieredRemeasurementRequestAdjuster(
                                new ArrayList<>(List.of(2546.0, 7931.0, 8264.0, 8360.0)),
                                new ArrayList<>(List.of(1.12, 0.94, 1.14, 1.01))),
                        new RoundingRemeasurementRequestAdjuster(5.0),
                        new PercentRemeasurementRequestAdjuster(-21.0),
                        new CapRemeasurementRequestAdjuster(19833.0))),
                new ArrayList<>(),
                4.0,
                87802.8);
    }
}
