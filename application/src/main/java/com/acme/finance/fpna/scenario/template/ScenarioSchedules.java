package com.acme.finance.fpna.scenario.template;

public final class ScenarioSchedules {
    private ScenarioSchedules() {}

    /** Starts a scenario schedule in status proposed. */
    public static ScenarioSchedule newScenarioSchedule(String code, String title) {
        return new ScenarioSchedule(code, title, "", "", 0, 0, ScenarioScheduleStatus.PROPOSED);
    }
}
