package com.acme.finance.fpna.headcountplan.assignment;

/** One step of the regional headcount plan item calculation. */
public interface RegionalHeadcountPlanItemStep {
    String describe();

    double adjust(RegionalHeadcountPlanItem item, double value);
}
