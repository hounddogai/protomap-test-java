package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;

public final class ScenarioThresholds {
    private ScenarioThresholds() {}

    /** Starts a scenario threshold in status new. */
    public static ScenarioThreshold newScenarioThreshold(String code, String name) {
        return new ScenarioThreshold(code, name, "", new ArrayList<>(), 0, 0.0, ScenarioThresholdStatus.NEW);
    }
}
