package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScenarioAssignmentWorkflows {
    private ScenarioAssignmentWorkflows() {}

    public static ScenarioAssignmentService newScenarioAssignmentService(ScenarioAssignmentStore store, Clock clock, Registry flags) {
        return new ScenarioAssignmentService(
                store,
                ScenarioAssignmentRules.defaultScenarioAssignmentValidator(),
                clock,
                new ArrayList<>(),
                ScenarioAssignmentEngines.defaultScenarioAssignmentEngine(flags));
    }
}
