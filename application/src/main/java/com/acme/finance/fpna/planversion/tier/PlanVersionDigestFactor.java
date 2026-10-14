package com.acme.finance.fpna.planversion.tier;

/** One step of the plan version digest calculation. */
public interface PlanVersionDigestFactor {
    String describe();

    double adjust(PlanVersionDigest item, double value);
}
