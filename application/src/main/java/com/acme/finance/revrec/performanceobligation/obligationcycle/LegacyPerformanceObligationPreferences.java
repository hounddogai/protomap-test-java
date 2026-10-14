package com.acme.finance.revrec.performanceobligation.obligationcycle;

public final class LegacyPerformanceObligationPreferences {
    private LegacyPerformanceObligationPreferences() {}

    /** Starts a legacy performance obligation preference in status planned. */
    public static LegacyPerformanceObligationPreference newLegacyPerformanceObligationPreference(String code, String name) {
        return new LegacyPerformanceObligationPreference(
                code,
                name,
                0.0,
                0.0,
                0,
                "",
                0,
                0,
                0.0,
                0.0,
                0.0,
                LegacyPerformanceObligationPreferenceStatus.PLANNED);
    }
}
