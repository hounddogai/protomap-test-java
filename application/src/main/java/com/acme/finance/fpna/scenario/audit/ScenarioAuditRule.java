package com.acme.finance.fpna.scenario.audit;

import java.util.List;

/** A rule a scenario audit must pass. Check returns its problems, or none. */
public interface ScenarioAuditRule {
    List<String> check(ScenarioAudit item);
}
