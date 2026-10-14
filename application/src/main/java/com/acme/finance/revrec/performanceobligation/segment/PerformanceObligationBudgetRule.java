package com.acme.finance.revrec.performanceobligation.segment;

import java.util.List;

/** A rule a performance obligation budget must pass. Check returns its problems, or none. */
public interface PerformanceObligationBudgetRule {
    List<String> check(PerformanceObligationBudget item);
}
