package com.acme.finance.fpna.scenario.audit;

public final class ScenarioRollups {
    private ScenarioRollups() {}

    /** Starts a scenario rollup in status idle. */
    public static ScenarioRollup newScenarioRollup(String code, String label) {
        return new ScenarioRollup(code, label, 0.0, 0, false, ScenarioRollupStatus.IDLE);
    }
}
