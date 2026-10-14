package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.List;

/** A rule a tiered performance obligation exception must pass. Check returns its problems, or none. */
public interface TieredPerformanceObligationExceptionRule {
    List<String> check(TieredPerformanceObligationException item);
}
