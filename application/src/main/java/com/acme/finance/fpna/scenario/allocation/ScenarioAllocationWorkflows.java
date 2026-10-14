package com.acme.finance.fpna.scenario.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScenarioAllocationWorkflows {
    private ScenarioAllocationWorkflows() {}

    public static ScenarioAllocationManager newScenarioAllocationManager(ScenarioAllocationStore store, Clock clock) {
        return new ScenarioAllocationManager(
                store,
                ScenarioAllocationRules.defaultScenarioAllocationValidator(),
                clock,
                new ArrayList<>(),
                ScenarioAllocationEngines.defaultScenarioAllocationEngine());
    }
}
