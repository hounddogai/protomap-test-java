package com.acme.finance.fpna.planversion.rollup;

/** One step of the plan version rollup calculation. */
public interface PlanVersionRollupFactor {
    String describe();

    double adjust(PlanVersionRollup item, double value);
}
