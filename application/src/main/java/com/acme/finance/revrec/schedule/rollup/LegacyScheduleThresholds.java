package com.acme.finance.revrec.schedule.rollup;

public final class LegacyScheduleThresholds {
    private LegacyScheduleThresholds() {}

    /** Starts a legacy schedule threshold in status requested. */
    public static LegacyScheduleThreshold newLegacyScheduleThreshold(String code, String name) {
        return new LegacyScheduleThreshold(
                code,
                name,
                0,
                "",
                0,
                "",
                0.0,
                0,
                "",
                LegacyScheduleThresholdStatus.REQUESTED);
    }
}
