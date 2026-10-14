package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.List;

/** A rule a performance obligation target must pass. Check returns its problems, or none. */
public interface PerformanceObligationTargetRule {
    List<String> check(PerformanceObligationTarget item);
}
