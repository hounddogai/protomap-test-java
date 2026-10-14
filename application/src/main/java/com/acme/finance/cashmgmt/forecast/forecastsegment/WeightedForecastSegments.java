package com.acme.finance.cashmgmt.forecast.forecastsegment;

public final class WeightedForecastSegments {
    private WeightedForecastSegments() {}

    /** Starts a weighted forecast segment in status proposed. */
    public static WeightedForecastSegment newWeightedForecastSegment(String code, String label) {
        return new WeightedForecastSegment(code, label, 0.0, 0, false, false, WeightedForecastSegmentStatus.PROPOSED);
    }
}
