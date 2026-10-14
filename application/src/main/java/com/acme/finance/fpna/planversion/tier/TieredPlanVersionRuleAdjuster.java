package com.acme.finance.fpna.planversion.tier;

/** One step of the tiered plan version rule calculation. */
public interface TieredPlanVersionRuleAdjuster {
    String describe();

    double adjust(TieredPlanVersionRule item, double value);
}
