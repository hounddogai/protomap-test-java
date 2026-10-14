package com.acme.finance.fpna.scenario.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScenarioForecastWorkflows {
    private ScenarioForecastWorkflows() {}

    public static ScenarioForecastWorkflow newScenarioForecastWorkflow(ScenarioForecastStore store, Clock clock) {
        return new ScenarioForecastWorkflow(
                store,
                ScenarioForecastRules.defaultScenarioForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
