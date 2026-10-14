package com.acme.finance.revrec.performanceobligation.segment;

import java.util.List;

/** A rule a performance obligation tier must pass. Check returns its problems, or none. */
public interface PerformanceObligationTierRule {
    List<String> check(PerformanceObligationTier item);
}
