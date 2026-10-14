package com.acme.finance.fpna.scenario.variance;

public final class ScenarioOverrides {
    private ScenarioOverrides() {}

    /** Starts a scenario override in status planned. */
    public static ScenarioOverride newScenarioOverride(String code, String label) {
        return new ScenarioOverride(code, label, "", 0.0, "", false, 0.0, ScenarioOverrideStatus.PLANNED);
    }
}
