package com.acme.finance.fpna.scenario.estimate;

public final class ScenarioEstimates {
    private ScenarioEstimates() {}

    /** Starts a scenario estimate in status planned. */
    public static ScenarioEstimate newScenarioEstimate(String code, String name) {
        return new ScenarioEstimate(code, name, 0, "", "", "", 0.0, 0, ScenarioEstimateStatus.PLANNED);
    }
}
