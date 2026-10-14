package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.HashMap;

public final class ForecastThresholds {
    private ForecastThresholds() {}

    /** Starts a forecast threshold in status created. */
    public static ForecastThreshold newForecastThreshold(String code, String label) {
        return new ForecastThreshold(
                code,
                label,
                0,
                "",
                false,
                0,
                0.0,
                new HashMap<>(),
                0,
                "",
                ForecastThresholdStatus.CREATED);
    }
}
