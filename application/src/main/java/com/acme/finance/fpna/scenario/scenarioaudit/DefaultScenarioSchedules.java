package com.acme.finance.fpna.scenario.scenarioaudit;

public final class DefaultScenarioSchedules {
    private DefaultScenarioSchedules() {}

    /** Starts a default scenario schedule in status idle. */
    public static DefaultScenarioSchedule newDefaultScenarioSchedule(String code, String name) {
        return new DefaultScenarioSchedule(
                code,
                name,
                "",
                0,
                0.0,
                "",
                0,
                "",
                "",
                "",
                "",
                DefaultScenarioScheduleStatus.IDLE);
    }
}
