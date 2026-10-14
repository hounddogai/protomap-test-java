package com.acme.finance.fpna.scenario.allocation;

public final class ScenarioTargets {
    private ScenarioTargets() {}

    /** Starts a scenario target in status open. */
    public static ScenarioTarget newScenarioTarget(String code, String label) {
        return new ScenarioTarget(code, label, "", "", 0, "", 0.0, false, 0, 0, ScenarioTargetStatus.OPEN);
    }
}
