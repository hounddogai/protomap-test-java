package com.acme.finance.fpna.scenario.ledger;

import java.util.List;

/** A rule a scenario ledger must pass. Check returns its problems, or none. */
public interface ScenarioLedgerRule {
    List<String> check(ScenarioLedger item);
}
