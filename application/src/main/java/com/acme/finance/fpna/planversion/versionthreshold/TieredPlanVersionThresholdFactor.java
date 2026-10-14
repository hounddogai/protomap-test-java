package com.acme.finance.fpna.planversion.versionthreshold;

/** One step of the tiered plan version threshold calculation. */
public interface TieredPlanVersionThresholdFactor {
    String describe();

    double adjust(TieredPlanVersionThreshold item, double value);
}
