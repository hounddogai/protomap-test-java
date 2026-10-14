package com.acme.finance.cashmgmt.pool.poolbudget;

/** One step of the legacy pool plan calculation. */
public interface LegacyPoolPlanAdjuster {
    String describe();

    double adjust(LegacyPoolPlan item, double value);
}
