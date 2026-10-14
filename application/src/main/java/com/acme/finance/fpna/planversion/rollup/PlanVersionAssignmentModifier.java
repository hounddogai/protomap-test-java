package com.acme.finance.fpna.planversion.rollup;

/** One step of the plan version assignment calculation. */
public interface PlanVersionAssignmentModifier {
    String describe();

    double adjust(PlanVersionAssignment item, double value);
}
