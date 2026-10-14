package com.acme.finance.fpna.scenario.scenarioaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalScenarioAuditWorkflows {
    private RegionalScenarioAuditWorkflows() {}

    public static RegionalScenarioAuditDesk newRegionalScenarioAuditDesk(RegionalScenarioAuditStore store, Clock clock) {
        return new RegionalScenarioAuditDesk(
                store,
                RegionalScenarioAuditRules.defaultRegionalScenarioAuditValidator(),
                clock,
                new ArrayList<>(),
                RegionalScenarioAuditEngines.defaultRegionalScenarioAuditEngine());
    }
}
