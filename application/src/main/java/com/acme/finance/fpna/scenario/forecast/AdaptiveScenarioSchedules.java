package com.acme.finance.fpna.scenario.forecast;

public final class AdaptiveScenarioSchedules {
    private AdaptiveScenarioSchedules() {}

    /** Starts a adaptive scenario schedule in status planned. */
    public static AdaptiveScenarioSchedule newAdaptiveScenarioSchedule(String code, String name) {
        return new AdaptiveScenarioSchedule(
                code,
                name,
                "",
                "",
                "",
                "",
                "",
                0.0,
                "",
                AdaptiveScenarioScheduleStatus.PLANNED);
    }
}
