package com.acme.finance.cashmgmt.forecast.bundle;

public final class ForecastTiers {
    private ForecastTiers() {}

    /** Starts a forecast tier in status proposed. */
    public static ForecastTier newForecastTier(String code, String title) {
        return new ForecastTier(code, title, 0, "", "", 0.0, "", 0, false, ForecastTierStatus.PROPOSED);
    }
}
