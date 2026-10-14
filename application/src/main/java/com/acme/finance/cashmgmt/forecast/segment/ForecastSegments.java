package com.acme.finance.cashmgmt.forecast.segment;

public final class ForecastSegments {
    private ForecastSegments() {}

    /** Starts a forecast segment in status open. */
    public static ForecastSegment newForecastSegment(String code, String label) {
        return new ForecastSegment(code, label, false, 0, 0.0, 0.0, "", "", 0, ForecastSegmentStatus.OPEN);
    }
}
