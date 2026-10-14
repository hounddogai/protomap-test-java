package com.acme.finance.cashmgmt.pool.budget;

/** One step of the pool budget calculation. */
public interface PoolBudgetFactor {
    String describe();

    double adjust(PoolBudget item, double value);
}
