package com.acme.finance.fpna.scenario.estimate;

public final class RegionalScenarioSchedules {
    private RegionalScenarioSchedules() {}

    /** Starts a regional scenario schedule in status requested. */
    public static RegionalScenarioSchedule newRegionalScenarioSchedule(String code, String label) {
        return new RegionalScenarioSchedule(
                code,
                label,
                0.0,
                false,
                "",
                0.0,
                0,
                "",
                0.0,
                RegionalScenarioScheduleStatus.REQUESTED);
    }
}
