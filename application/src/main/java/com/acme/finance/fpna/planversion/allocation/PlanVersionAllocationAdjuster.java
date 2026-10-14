package com.acme.finance.fpna.planversion.allocation;

/** One step of the plan version allocation calculation. */
public interface PlanVersionAllocationAdjuster {
    String describe();

    double adjust(PlanVersionAllocation item, double value);
}
