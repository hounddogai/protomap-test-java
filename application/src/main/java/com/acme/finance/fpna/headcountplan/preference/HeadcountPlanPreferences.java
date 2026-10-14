package com.acme.finance.fpna.headcountplan.preference;

public final class HeadcountPlanPreferences {
    private HeadcountPlanPreferences() {}

    /** Starts a headcount plan preference in status draft. */
    public static HeadcountPlanPreference newHeadcountPlanPreference(String code, String label) {
        return new HeadcountPlanPreference(
                code,
                label,
                0,
                0.0,
                "",
                0.0,
                0,
                "",
                0.0,
                HeadcountPlanPreferenceStatus.DRAFT);
    }
}
