package com.acme.finance.leasing.remeasurement.policy;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementSummaryEngines {
    private RemeasurementSummaryEngines() {}

    public static RemeasurementSummaryEngine defaultRemeasurementSummaryEngine() {
        return new RemeasurementSummaryEngine(
                new ArrayList<>(List.of(
                        new RemeasurementSummaryScoreOffsetAdjuster(0.63),
                        new CapRemeasurementSummaryAdjuster(35560.0),
                        new TieredRemeasurementSummaryAdjuster(
                                new ArrayList<>(List.of(279.0, 8755.0, 9672.0)),
                                new ArrayList<>(List.of(0.81, 1.15, 1.0))),
                        new MinimumRemeasurementSummaryAdjuster(3.9),
                        new PercentRemeasurementSummaryAdjuster(12.1))),
                new ArrayList<>(),
                0.8,
                5247.1);
    }
}
