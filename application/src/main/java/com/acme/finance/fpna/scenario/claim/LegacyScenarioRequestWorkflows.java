package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyScenarioRequestWorkflows {
    private LegacyScenarioRequestWorkflows() {}

    public static LegacyScenarioRequestWorkflow newLegacyScenarioRequestWorkflow(LegacyScenarioRequestStore store, Clock clock) {
        return new LegacyScenarioRequestWorkflow(
                store,
                LegacyScenarioRequestRules.defaultLegacyScenarioRequestValidator(),
                clock,
                new ArrayList<>(),
                LegacyScenarioRequestEngines.defaultLegacyScenarioRequestEngine());
    }
}
