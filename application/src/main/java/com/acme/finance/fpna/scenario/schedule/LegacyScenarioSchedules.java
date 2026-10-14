package com.acme.finance.fpna.scenario.schedule;

public final class LegacyScenarioSchedules {
    private LegacyScenarioSchedules() {}

    /** Starts a legacy scenario schedule in status draft. */
    public static LegacyScenarioSchedule newLegacyScenarioSchedule(String code, String title) {
        return new LegacyScenarioSchedule(
                code,
                title,
                "",
                0.0,
                0,
                0,
                0.0,
                "",
                0.0,
                "",
                LegacyScenarioScheduleStatus.DRAFT);
    }
}
