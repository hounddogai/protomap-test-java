package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledScenarioSummaryWorkflows {
    private ScheduledScenarioSummaryWorkflows() {}

    public static ScheduledScenarioSummaryService newScheduledScenarioSummaryService(ScheduledScenarioSummaryStore store, Clock clock) {
        return new ScheduledScenarioSummaryService(
                store,
                ScheduledScenarioSummaryRules.defaultScheduledScenarioSummaryValidator(),
                clock,
                new ArrayList<>());
    }
}
