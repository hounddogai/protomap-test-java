package com.acme.finance.cashmgmt.pool.budget;

import java.util.List;

/** A rule a pool budget must pass. Check returns its problems, or none. */
public interface PoolBudgetRule {
    List<String> check(PoolBudget item);
}
