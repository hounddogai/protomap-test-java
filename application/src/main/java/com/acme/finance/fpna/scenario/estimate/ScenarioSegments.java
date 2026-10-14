package com.acme.finance.fpna.scenario.estimate;

public final class ScenarioSegments {
    private ScenarioSegments() {}

    /** Starts a scenario segment in status new. */
    public static ScenarioSegment newScenarioSegment(String code, String label) {
        return new ScenarioSegment(code, label, "", "", 0.0, ScenarioSegmentStatus.NEW);
    }
}
