package com.acme.finance.fpna.headcountplan.planledger;

/** One step of the headcount plan policy calculation. */
public interface HeadcountPlanPolicyAdjuster {
    String describe();

    double adjust(HeadcountPlanPolicy item, double value);
}
