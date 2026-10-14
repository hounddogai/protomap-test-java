package com.acme.finance.fpna.scenario.audit;

public final class ScenarioSnapshots {
    private ScenarioSnapshots() {}

    /** Starts a scenario snapshot in status proposed. */
    public static ScenarioSnapshot newScenarioSnapshot(String code, String label) {
        return new ScenarioSnapshot(code, label, "", "", 0.0, 0, 0.0, "", 0.0, ScenarioSnapshotStatus.PROPOSED);
    }
}
