package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.ArrayList;
import java.util.List;

public final class RollingRemeasurementSummaryEngines {
    private RollingRemeasurementSummaryEngines() {}

    public static RollingRemeasurementSummaryEngine defaultRollingRemeasurementSummaryEngine() {
        return new RollingRemeasurementSummaryEngine(
                new ArrayList<>(List.of(
                        new CapRollingRemeasurementSummaryAdjuster(17950.0),
                        new PercentRollingRemeasurementSummaryAdjuster(13.7),
                        new RollingRemeasurementSummaryBatchSizeOffsetAdjuster(1.17),
                        new MinimumRollingRemeasurementSummaryAdjuster(28.2),
                        new TieredRollingRemeasurementSummaryAdjuster(
                                new ArrayList<>(List.of(4982.0, 5962.0, 6648.0)),
                                new ArrayList<>(List.of(0.99, 0.85, 1.06))))),
                new ArrayList<>(),
                4.7,
                61150.0);
    }
}
