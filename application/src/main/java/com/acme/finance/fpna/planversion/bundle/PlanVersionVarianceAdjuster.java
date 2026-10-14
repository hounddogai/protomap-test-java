package com.acme.finance.fpna.planversion.bundle;

/** One step of the plan version variance calculation. */
public interface PlanVersionVarianceAdjuster {
    String describe();

    double adjust(PlanVersionVariance item, double value);
}
