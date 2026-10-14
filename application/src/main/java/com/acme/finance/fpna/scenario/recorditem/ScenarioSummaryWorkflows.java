package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScenarioSummaryWorkflows {
    private ScenarioSummaryWorkflows() {}

    public static ScenarioSummaryManager newScenarioSummaryManager(ScenarioSummaryStore store, Clock clock) {
        return new ScenarioSummaryManager(
                store,
                ScenarioSummaryRules.defaultScenarioSummaryValidator(),
                clock,
                new ArrayList<>());
    }
}
