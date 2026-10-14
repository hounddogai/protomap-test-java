package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

public final class SeasonalPerformanceObligationSegments {
    private SeasonalPerformanceObligationSegments() {}

    /** Starts a seasonal performance obligation segment in status open. */
    public static SeasonalPerformanceObligationSegment newSeasonalPerformanceObligationSegment(String code, String label) {
        return new SeasonalPerformanceObligationSegment(
                code,
                label,
                0,
                "",
                false,
                "",
                "",
                0.0,
                SeasonalPerformanceObligationSegmentStatus.OPEN);
    }
}
