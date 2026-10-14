package com.acme.finance.revrec.performanceobligation.preference;

public final class PerformanceObligationPreferences {
    private PerformanceObligationPreferences() {}

    /** Starts a performance obligation preference in status draft. */
    public static PerformanceObligationPreference newPerformanceObligationPreference(String code, String title) {
        return new PerformanceObligationPreference(
                code,
                title,
                0,
                0,
                0,
                0.0,
                "",
                "",
                0.0,
                PerformanceObligationPreferenceStatus.DRAFT);
    }
}
