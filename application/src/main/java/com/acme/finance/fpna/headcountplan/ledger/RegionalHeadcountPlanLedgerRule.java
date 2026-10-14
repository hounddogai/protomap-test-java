package com.acme.finance.fpna.headcountplan.ledger;

import java.util.List;

/** A rule a regional headcount plan ledger must pass. Check returns its problems, or none. */
public interface RegionalHeadcountPlanLedgerRule {
    List<String> check(RegionalHeadcountPlanLedger item);
}
