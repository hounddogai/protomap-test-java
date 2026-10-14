package com.acme.finance.fpna.headcountplan.milestone;

/** One step of the headcount plan claim calculation. */
public interface HeadcountPlanClaimAdjuster {
    String describe();

    double adjust(HeadcountPlanClaim item, double value);
}
