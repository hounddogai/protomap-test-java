package com.acme.finance.fpna.headcountplan.forecast;

public final class DefaultHeadcountPlanPreferences {
    private DefaultHeadcountPlanPreferences() {}

    /** Starts a default headcount plan preference in status new. */
    public static DefaultHeadcountPlanPreference newDefaultHeadcountPlanPreference(String code, String name) {
        return new DefaultHeadcountPlanPreference(
                code,
                name,
                0,
                "",
                "",
                0.0,
                "",
                0,
                0,
                0,
                0.0,
                DefaultHeadcountPlanPreferenceStatus.NEW);
    }
}
