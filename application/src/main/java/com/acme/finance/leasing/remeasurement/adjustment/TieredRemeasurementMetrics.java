package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.HashMap;

public final class TieredRemeasurementMetrics {
    private TieredRemeasurementMetrics() {}

    /** Starts a tiered remeasurement metric in status proposed. */
    public static TieredRemeasurementMetric newTieredRemeasurementMetric(String code, String name) {
        return new TieredRemeasurementMetric(
                code,
                name,
                new HashMap<>(),
                0,
                "",
                0,
                0,
                TieredRemeasurementMetricStatus.PROPOSED);
    }
}
