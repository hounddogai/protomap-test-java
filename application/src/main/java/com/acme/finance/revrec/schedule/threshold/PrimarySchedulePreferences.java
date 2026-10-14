package com.acme.finance.revrec.schedule.threshold;

public final class PrimarySchedulePreferences {
    private PrimarySchedulePreferences() {}

    /** Starts a primary schedule preference in status draft. */
    public static PrimarySchedulePreference newPrimarySchedulePreference(String code, String title) {
        return new PrimarySchedulePreference(
                code,
                title,
                0,
                0,
                0.0,
                false,
                "",
                "",
                "",
                "",
                PrimarySchedulePreferenceStatus.DRAFT);
    }
}
