package com.acme.finance.revrec.performanceobligation.window;

public final class PerformanceObligationProfiles {
    private PerformanceObligationProfiles() {}

    /** Starts a performance obligation profile in status proposed. */
    public static PerformanceObligationProfile newPerformanceObligationProfile(String code, String title) {
        return new PerformanceObligationProfile(
                code,
                title,
                0,
                false,
                0.0,
                0,
                false,
                PerformanceObligationProfileStatus.PROPOSED);
    }
}
