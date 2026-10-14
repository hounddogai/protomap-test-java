package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScenarioThresholdWorkflows {
    private ScenarioThresholdWorkflows() {}

    public static ScenarioThresholdManager newScenarioThresholdManager(ScenarioThresholdStore store, Clock clock) {
        return new ScenarioThresholdManager(
                store,
                ScenarioThresholdRules.defaultScenarioThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
