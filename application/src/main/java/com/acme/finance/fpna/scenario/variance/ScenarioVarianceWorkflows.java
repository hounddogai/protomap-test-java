package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScenarioVarianceWorkflows {
    private ScenarioVarianceWorkflows() {}

    public static ScenarioVarianceManager newScenarioVarianceManager(ScenarioVarianceStore store, Clock clock, Registry flags) {
        return new ScenarioVarianceManager(
                store,
                ScenarioVarianceRules.defaultScenarioVarianceValidator(),
                clock,
                new ArrayList<>(),
                ScenarioVarianceEngines.defaultScenarioVarianceEngine(flags));
    }
}
