package com.acme.finance.fpna.scenario.notice;

public final class ScenarioTiers {
    private ScenarioTiers() {}

    /** Starts a scenario tier in status planned. */
    public static ScenarioTier newScenarioTier(String code, String label) {
        return new ScenarioTier(code, label, 0, false, "", "", 0.0, 0.0, ScenarioTierStatus.PLANNED);
    }
}
