package com.acme.finance.cashmgmt.pool.threshold;

/** One step of the tiered pool budget calculation. */
public interface TieredPoolBudgetAdjuster {
    String describe();

    double adjust(TieredPoolBudget item, double value);
}
