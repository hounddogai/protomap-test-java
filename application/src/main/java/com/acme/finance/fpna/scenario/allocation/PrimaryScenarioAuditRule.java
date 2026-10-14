package com.acme.finance.fpna.scenario.allocation;

import java.util.List;

/** A rule a primary scenario audit must pass. Check returns its problems, or none. */
public interface PrimaryScenarioAuditRule {
    List<String> check(PrimaryScenarioAudit item);
}
