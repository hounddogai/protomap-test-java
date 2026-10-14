package com.acme.finance.revrec.schedule.segment;

public final class LegacyScheduleTargets {
    private LegacyScheduleTargets() {}

    /** Starts a legacy schedule target in status created. */
    public static LegacyScheduleTarget newLegacyScheduleTarget(String code, String name) {
        return new LegacyScheduleTarget(
                code,
                name,
                "",
                0.0,
                "",
                0.0,
                0.0,
                "",
                0.0,
                0.0,
                LegacyScheduleTargetStatus.CREATED);
    }
}
