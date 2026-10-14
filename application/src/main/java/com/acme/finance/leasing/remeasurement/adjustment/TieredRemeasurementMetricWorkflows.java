package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredRemeasurementMetricWorkflows {
    private TieredRemeasurementMetricWorkflows() {}

    public static TieredRemeasurementMetricService newTieredRemeasurementMetricService(TieredRemeasurementMetricStore store, Clock clock) {
        return new TieredRemeasurementMetricService(
                store,
                TieredRemeasurementMetricRules.defaultTieredRemeasurementMetricValidator(),
                clock,
                new ArrayList<>(),
                TieredRemeasurementMetricEngines.defaultTieredRemeasurementMetricEngine());
    }
}
