package com.acme.finance.fpna.scenario.variance;

public final class ScenarioVariances {
    private ScenarioVariances() {}

    /** Starts a scenario variance in status new. */
    public static ScenarioVariance newScenarioVariance(String code, String title) {
        return new ScenarioVariance(code, title, 0, "", "", "", 0.0, "", 0, 0, 0.0, ScenarioVarianceStatus.NEW);
    }
}
