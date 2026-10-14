package com.acme.finance.cashmgmt.forecast.target;

import java.util.HashMap;

public final class WeightedForecastVariances {
    private WeightedForecastVariances() {}

    /** Starts a weighted forecast variance in status requested. */
    public static WeightedForecastVariance newWeightedForecastVariance(String code, String label) {
        return new WeightedForecastVariance(
                code,
                label,
                0.0,
                new HashMap<>(),
                0,
                0,
                0.0,
                0.0,
                WeightedForecastVarianceStatus.REQUESTED);
    }
}
