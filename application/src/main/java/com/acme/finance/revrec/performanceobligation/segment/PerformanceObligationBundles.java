package com.acme.finance.revrec.performanceobligation.segment;

public final class PerformanceObligationBundles {
    private PerformanceObligationBundles() {}

    /** Starts a performance obligation bundle in status idle. */
    public static PerformanceObligationBundle newPerformanceObligationBundle(String code, String label) {
        return new PerformanceObligationBundle(code, label, 0, 0.0, "", false, PerformanceObligationBundleStatus.IDLE);
    }
}
