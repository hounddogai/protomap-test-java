package com.acme.finance.fpna.headcountplan.tier;

/** One step of the headcount plan summary calculation. */
public interface HeadcountPlanSummaryFactor {
    String describe();

    double adjust(HeadcountPlanSummary item, double value);
}
