package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.List;

/** A rule a global performance obligation ledger must pass. Check returns its problems, or none. */
public interface GlobalPerformanceObligationLedgerRule {
    List<String> check(GlobalPerformanceObligationLedger item);
}
