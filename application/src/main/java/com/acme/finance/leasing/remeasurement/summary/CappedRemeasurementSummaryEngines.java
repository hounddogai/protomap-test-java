package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;

public final class CappedRemeasurementSummaryEngines {
    private CappedRemeasurementSummaryEngines() {}

    public static CappedRemeasurementSummaryEngine defaultCappedRemeasurementSummaryEngine() {
        return new CappedRemeasurementSummaryEngine(
                new ArrayList<>(List.of(
                        new RoundingCappedRemeasurementSummaryAdjuster(0.1),
                        new PercentCappedRemeasurementSummaryAdjuster(-6.3),
                        new MinimumCappedRemeasurementSummaryAdjuster(25.0))),
                new ArrayList<>(),
                1.3,
                43304.9);
    }
}
