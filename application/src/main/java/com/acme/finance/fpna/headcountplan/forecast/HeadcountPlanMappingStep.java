package com.acme.finance.fpna.headcountplan.forecast;

/** One step of the headcount plan mapping calculation. */
public interface HeadcountPlanMappingStep {
    String describe();

    double adjust(HeadcountPlanMapping item, double value);
}
