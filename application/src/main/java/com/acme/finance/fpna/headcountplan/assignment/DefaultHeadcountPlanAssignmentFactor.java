package com.acme.finance.fpna.headcountplan.assignment;

/** One step of the default headcount plan assignment calculation. */
public interface DefaultHeadcountPlanAssignmentFactor {
    String describe();

    double adjust(DefaultHeadcountPlanAssignment item, double value);
}
