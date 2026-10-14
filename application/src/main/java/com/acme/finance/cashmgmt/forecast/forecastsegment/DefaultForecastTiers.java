package com.acme.finance.cashmgmt.forecast.forecastsegment;

public final class DefaultForecastTiers {
    private DefaultForecastTiers() {}

    /** Starts a default forecast tier in status new. */
    public static DefaultForecastTier newDefaultForecastTier(String code, String label) {
        return new DefaultForecastTier(code, label, 0.0, false, 0, DefaultForecastTierStatus.NEW);
    }
}
