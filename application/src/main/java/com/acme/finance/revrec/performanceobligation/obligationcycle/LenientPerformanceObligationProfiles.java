package com.acme.finance.revrec.performanceobligation.obligationcycle;

public final class LenientPerformanceObligationProfiles {
    private LenientPerformanceObligationProfiles() {}

    /** Starts a lenient performance obligation profile in status open. */
    public static LenientPerformanceObligationProfile newLenientPerformanceObligationProfile(String code, String name) {
        return new LenientPerformanceObligationProfile(
                code,
                name,
                0.0,
                0,
                "",
                LenientPerformanceObligationProfileStatus.OPEN);
    }
}
