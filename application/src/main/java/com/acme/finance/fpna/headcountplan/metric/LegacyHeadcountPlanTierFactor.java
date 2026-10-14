package com.acme.finance.fpna.headcountplan.metric;

/** One step of the legacy headcount plan tier calculation. */
public interface LegacyHeadcountPlanTierFactor {
    String describe();

    double adjust(LegacyHeadcountPlanTier item, double value);
}
