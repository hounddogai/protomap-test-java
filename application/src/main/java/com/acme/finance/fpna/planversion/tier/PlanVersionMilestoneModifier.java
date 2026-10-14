package com.acme.finance.fpna.planversion.tier;

/** One step of the plan version milestone calculation. */
public interface PlanVersionMilestoneModifier {
    String describe();

    double adjust(PlanVersionMilestone item, double value);
}
