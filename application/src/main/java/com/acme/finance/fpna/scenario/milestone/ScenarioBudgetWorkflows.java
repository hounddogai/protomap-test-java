package com.acme.finance.fpna.scenario.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScenarioBudgetWorkflows {
    private ScenarioBudgetWorkflows() {}

    public static ScenarioBudgetManager newScenarioBudgetManager(ScenarioBudgetStore store, Clock clock) {
        return new ScenarioBudgetManager(
                store,
                ScenarioBudgetRules.defaultScenarioBudgetValidator(),
                clock,
                new ArrayList<>(),
                ScenarioBudgetEngines.defaultScenarioBudgetEngine());
    }
}
