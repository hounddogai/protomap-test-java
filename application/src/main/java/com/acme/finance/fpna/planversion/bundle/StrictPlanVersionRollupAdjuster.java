package com.acme.finance.fpna.planversion.bundle;

/** One step of the strict plan version rollup calculation. */
public interface StrictPlanVersionRollupAdjuster {
    String describe();

    double adjust(StrictPlanVersionRollup item, double value);
}
