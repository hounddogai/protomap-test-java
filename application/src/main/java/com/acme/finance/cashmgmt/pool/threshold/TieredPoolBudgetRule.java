package com.acme.finance.cashmgmt.pool.threshold;

import java.util.List;

/** A rule a tiered pool budget must pass. Check returns its problems, or none. */
public interface TieredPoolBudgetRule {
    List<String> check(TieredPoolBudget item);
}
