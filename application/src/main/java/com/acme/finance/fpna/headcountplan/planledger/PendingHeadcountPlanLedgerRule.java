package com.acme.finance.fpna.headcountplan.planledger;

import java.util.List;

/** A rule a pending headcount plan ledger must pass. Check returns its problems, or none. */
public interface PendingHeadcountPlanLedgerRule {
    List<String> check(PendingHeadcountPlanLedger item);
}
