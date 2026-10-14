package com.acme.finance.fpna.headcountplan.planbundle;

/** One step of the headcount plan group calculation. */
public interface HeadcountPlanGroupStep {
    String describe();

    double adjust(HeadcountPlanGroup item, double value);
}
