package com.acme.finance.fpna.allocation.plan;

/** One step of the allocation plan calculation. */
public interface AllocationPlanModifier {
    String describe();

    double adjust(AllocationPlan item, double value);
}
