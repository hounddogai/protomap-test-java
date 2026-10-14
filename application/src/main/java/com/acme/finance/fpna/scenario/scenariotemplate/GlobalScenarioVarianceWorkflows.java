package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalScenarioVarianceWorkflows {
    private GlobalScenarioVarianceWorkflows() {}

    public static GlobalScenarioVarianceWorkflow newGlobalScenarioVarianceWorkflow(GlobalScenarioVarianceStore store, Clock clock) {
        return new GlobalScenarioVarianceWorkflow(
                store,
                GlobalScenarioVarianceRules.defaultGlobalScenarioVarianceValidator(),
                clock,
                new ArrayList<>());
    }
}
