package com.acme.finance.fpna.planversion.preference;

/** One step of the strict plan version threshold calculation. */
public interface StrictPlanVersionThresholdFactor {
    String describe();

    double adjust(StrictPlanVersionThreshold item, double value);
}
