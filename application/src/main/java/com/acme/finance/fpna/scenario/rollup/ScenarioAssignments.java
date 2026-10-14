package com.acme.finance.fpna.scenario.rollup;

public final class ScenarioAssignments {
    private ScenarioAssignments() {}

    /** Starts a scenario assignment in status new. */
    public static ScenarioAssignment newScenarioAssignment(String code, String name) {
        return new ScenarioAssignment(code, name, 0.0, 0.0, 0, ScenarioAssignmentStatus.NEW);
    }
}
