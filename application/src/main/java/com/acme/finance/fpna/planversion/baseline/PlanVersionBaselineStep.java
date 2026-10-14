package com.acme.finance.fpna.planversion.baseline;

/** One step of the plan version baseline calculation. */
public interface PlanVersionBaselineStep {
    String describe();

    double adjust(PlanVersionBaseline item, double value);
}
