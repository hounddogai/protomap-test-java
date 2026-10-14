package com.acme.finance.fpna.planversion.variance;

import java.util.List;

/** A rule a plan version ledger must pass. Check returns its problems, or none. */
public interface PlanVersionLedgerRule {
    List<String> check(PlanVersionLedger item);
}
