package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultScenarioWindowWorkflows {
    private DefaultScenarioWindowWorkflows() {}

    public static DefaultScenarioWindowWorkflow newDefaultScenarioWindowWorkflow(DefaultScenarioWindowStore store, Clock clock) {
        return new DefaultScenarioWindowWorkflow(
                store,
                DefaultScenarioWindowRules.defaultDefaultScenarioWindowValidator(),
                clock,
                new ArrayList<>(),
                DefaultScenarioWindowEngines.defaultDefaultScenarioWindowEngine());
    }
}
