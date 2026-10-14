package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.List;

/** A rule a strict performance obligation plan must pass. Check returns its problems, or none. */
public interface StrictPerformanceObligationPlanRule {
    List<String> check(StrictPerformanceObligationPlan item);
}
