package com.acme.finance.fpna.planversion.allocation;

/** One step of the weighted plan version tier calculation. */
public interface WeightedPlanVersionTierModifier {
    String describe();

    double adjust(WeightedPlanVersionTier item, double value);
}
