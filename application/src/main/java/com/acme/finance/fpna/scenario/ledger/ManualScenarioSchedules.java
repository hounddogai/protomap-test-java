package com.acme.finance.fpna.scenario.ledger;

public final class ManualScenarioSchedules {
    private ManualScenarioSchedules() {}

    /** Starts a manual scenario schedule in status planned. */
    public static ManualScenarioSchedule newManualScenarioSchedule(String code, String title) {
        return new ManualScenarioSchedule(
                code,
                title,
                0,
                "",
                0.0,
                0.0,
                0,
                "",
                0.0,
                "",
                "",
                ManualScenarioScheduleStatus.PLANNED);
    }
}
