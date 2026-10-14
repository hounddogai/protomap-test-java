package com.acme.finance.fpna.scenario.ledger;

import java.util.List;

/** A rule a scheduled scenario summary must pass. Check returns its problems, or none. */
public interface ScheduledScenarioSummaryRule {
    List<String> check(ScheduledScenarioSummary item);
}
