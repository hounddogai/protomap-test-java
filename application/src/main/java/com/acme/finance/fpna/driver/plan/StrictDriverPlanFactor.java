package com.acme.finance.fpna.driver.plan;

/** One step of the strict driver plan calculation. */
public interface StrictDriverPlanFactor {
    String describe();

    double adjust(StrictDriverPlan item, double value);
}
