package com.acme.finance.fpna.planversion.variance;

/** One step of the plan version metric calculation. */
public interface PlanVersionMetricAdjuster {
    String describe();

    double adjust(PlanVersionMetric item, double value);
}
