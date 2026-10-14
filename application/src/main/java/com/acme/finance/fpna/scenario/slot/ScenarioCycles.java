package com.acme.finance.fpna.scenario.slot;

public final class ScenarioCycles {
    private ScenarioCycles() {}

    /** Starts a scenario cycle in status proposed. */
    public static ScenarioCycle newScenarioCycle(String code, String name) {
        return new ScenarioCycle(code, name, 0, 0, 0, 0, 0, "", false, ScenarioCycleStatus.PROPOSED);
    }
}
