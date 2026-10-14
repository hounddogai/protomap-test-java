package com.acme.finance.revrec.performanceobligation.window;

public final class PerformanceObligationManifests {
    private PerformanceObligationManifests() {}

    /** Starts a performance obligation manifest in status proposed. */
    public static PerformanceObligationManifest newPerformanceObligationManifest(String code, String name) {
        return new PerformanceObligationManifest(
                code,
                name,
                0.0,
                0,
                0.0,
                false,
                "",
                0.0,
                0.0,
                0.0,
                "",
                PerformanceObligationManifestStatus.PROPOSED);
    }
}
