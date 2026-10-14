package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.List;

/** A rule a regional scenario audit must pass. Check returns its problems, or none. */
public interface RegionalScenarioAuditRule {
    List<String> check(RegionalScenarioAudit item);
}
