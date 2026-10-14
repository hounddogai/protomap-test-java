package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

public final class SeasonalPerformanceObligationBundles {
    private SeasonalPerformanceObligationBundles() {}

    /** Starts a seasonal performance obligation bundle in status proposed. */
    public static SeasonalPerformanceObligationBundle newSeasonalPerformanceObligationBundle(String code, String label) {
        return new SeasonalPerformanceObligationBundle(
                code,
                label,
                0,
                "",
                "",
                SeasonalPerformanceObligationBundleStatus.PROPOSED);
    }
}
