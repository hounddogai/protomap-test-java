package com.acme.finance.fpna.scenario.rollup;

import java.util.HashMap;

public final class ScenarioGroups {
    private ScenarioGroups() {}

    /** Starts a scenario group in status open. */
    public static ScenarioGroup newScenarioGroup(String code, String label) {
        return new ScenarioGroup(code, label, 0.0, new HashMap<>(), "", "", ScenarioGroupStatus.OPEN);
    }
}
