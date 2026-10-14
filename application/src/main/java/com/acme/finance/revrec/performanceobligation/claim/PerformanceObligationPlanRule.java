package com.acme.finance.revrec.performanceobligation.claim;

import java.util.List;

/** A rule a performance obligation plan must pass. Check returns its problems, or none. */
public interface PerformanceObligationPlanRule {
    List<String> check(PerformanceObligationPlan item);
}
