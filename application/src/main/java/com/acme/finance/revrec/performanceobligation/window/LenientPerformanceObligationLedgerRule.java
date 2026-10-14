package com.acme.finance.revrec.performanceobligation.window;

import java.util.List;

/** A rule a lenient performance obligation ledger must pass. Check returns its problems, or none. */
public interface LenientPerformanceObligationLedgerRule {
    List<String> check(LenientPerformanceObligationLedger item);
}
