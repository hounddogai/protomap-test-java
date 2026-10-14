package com.acme.finance.fpna.headcountplan.draft;

/** One step of the regional headcount plan group calculation. */
public interface RegionalHeadcountPlanGroupFactor {
    String describe();

    double adjust(RegionalHeadcountPlanGroup item, double value);
}
