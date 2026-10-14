package com.acme.finance.fpna.scenario.scenariotemplate;

public final class GlobalScenarioVariances {
    private GlobalScenarioVariances() {}

    /** Starts a global scenario variance in status open. */
    public static GlobalScenarioVariance newGlobalScenarioVariance(String code, String label) {
        return new GlobalScenarioVariance(
                code,
                label,
                false,
                "",
                "",
                0,
                0.0,
                0.0,
                "",
                0.0,
                GlobalScenarioVarianceStatus.OPEN);
    }
}
