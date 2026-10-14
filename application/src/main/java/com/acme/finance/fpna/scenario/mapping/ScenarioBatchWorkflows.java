package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScenarioBatchWorkflows {
    private ScenarioBatchWorkflows() {}

    public static ScenarioBatchService newScenarioBatchService(ScenarioBatchStore store, Clock clock, Registry flags) {
        return new ScenarioBatchService(
                store,
                ScenarioBatchRules.defaultScenarioBatchValidator(),
                clock,
                new ArrayList<>(),
                ScenarioBatchEngines.defaultScenarioBatchEngine(flags));
    }
}
