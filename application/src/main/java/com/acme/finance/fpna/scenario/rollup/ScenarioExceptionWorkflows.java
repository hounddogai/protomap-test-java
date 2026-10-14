package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScenarioExceptionWorkflows {
    private ScenarioExceptionWorkflows() {}

    public static ScenarioExceptionDesk newScenarioExceptionDesk(ScenarioExceptionStore store, Clock clock, Registry flags) {
        return new ScenarioExceptionDesk(
                store,
                ScenarioExceptionRules.defaultScenarioExceptionValidator(),
                clock,
                new ArrayList<>(),
                ScenarioExceptionEngines.defaultScenarioExceptionEngine(flags));
    }
}
