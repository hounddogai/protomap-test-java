package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.List;

/** A rule a primary pool budget must pass. Check returns its problems, or none. */
public interface PrimaryPoolBudgetRule {
    List<String> check(PrimaryPoolBudget item);
}
