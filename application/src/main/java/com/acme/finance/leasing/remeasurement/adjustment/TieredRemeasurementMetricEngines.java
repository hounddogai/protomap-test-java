package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class TieredRemeasurementMetricEngines {
    private TieredRemeasurementMetricEngines() {}

    public static TieredRemeasurementMetricEngine defaultTieredRemeasurementMetricEngine() {
        return new TieredRemeasurementMetricEngine(
                new ArrayList<>(List.of(
                        new TieredRemeasurementMetricQuantityOffsetAdjuster(0.98),
                        new CapTieredRemeasurementMetricAdjuster(48428.0),
                        new MinimumTieredRemeasurementMetricAdjuster(8.3))),
                new ArrayList<>(),
                3.5,
                29181.3);
    }
}
