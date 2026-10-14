package com.acme.finance.fpna.planversion.threshold;

/** One step of the plan version threshold calculation. */
public interface PlanVersionThresholdModifier {
    String describe();

    double adjust(PlanVersionThreshold item, double value);
}
