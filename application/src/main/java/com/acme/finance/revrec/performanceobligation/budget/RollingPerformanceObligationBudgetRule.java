package com.acme.finance.revrec.performanceobligation.budget;

import java.util.List;

/** A rule a rolling performance obligation budget must pass. Check returns its problems, or none. */
public interface RollingPerformanceObligationBudgetRule {
    List<String> check(RollingPerformanceObligationBudget item);
}
