package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.List;

/** A rule a performance obligation adjustment must pass. Check returns its problems, or none. */
public interface PerformanceObligationAdjustmentRule {
    List<String> check(PerformanceObligationAdjustment item);
}
