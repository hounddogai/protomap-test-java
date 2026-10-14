package com.acme.finance.fpna.scenario.mapping;

public final class ScenarioBatches {
    private ScenarioBatches() {}

    /** Starts a scenario batch in status proposed. */
    public static ScenarioBatch newScenarioBatch(String code, String label) {
        return new ScenarioBatch(code, label, "", 0, 0, "", 0.0, 0, "", ScenarioBatchStatus.PROPOSED);
    }
}
