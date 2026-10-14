package com.acme.finance.fpna.planversion.policy;

/** One step of the tiered plan version override calculation. */
public interface TieredPlanVersionOverrideAdjuster {
    String describe();

    double adjust(TieredPlanVersionOverride item, double value);
}
