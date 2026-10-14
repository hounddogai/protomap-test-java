package com.acme.finance.fpna.scenario.proposal;

public final class ScenarioBaselines {
    private ScenarioBaselines() {}

    /** Starts a scenario baseline in status idle. */
    public static ScenarioBaseline newScenarioBaseline(String code, String name) {
        return new ScenarioBaseline(code, name, 0, false, "", 0.0, 0, 0, ScenarioBaselineStatus.IDLE);
    }
}
