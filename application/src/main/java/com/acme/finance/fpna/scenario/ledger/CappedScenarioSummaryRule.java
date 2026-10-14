package com.acme.finance.fpna.scenario.ledger;

import java.util.List;

/** A rule a capped scenario summary must pass. Check returns its problems, or none. */
public interface CappedScenarioSummaryRule {
    List<String> check(CappedScenarioSummary item);
}
