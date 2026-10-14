package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScenarioRequestWorkflows {
    private ScenarioRequestWorkflows() {}

    public static ScenarioRequestDesk newScenarioRequestDesk(ScenarioRequestStore store, Clock clock, Registry flags) {
        return new ScenarioRequestDesk(
                store,
                ScenarioRequestRules.defaultScenarioRequestValidator(),
                clock,
                new ArrayList<>(),
                ScenarioRequestEngines.defaultScenarioRequestEngine(flags));
    }
}
