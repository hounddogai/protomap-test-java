package com.acme.finance.fpna.planversion.ledger;

import java.util.List;

/** A rule a strict plan version ledger must pass. Check returns its problems, or none. */
public interface StrictPlanVersionLedgerRule {
    List<String> check(StrictPlanVersionLedger item);
}
