package com.acme.finance.investor.allocation.claim;

/** One step of the allocation milestone calculation. */
public interface AllocationMilestoneStep {
    String describe();

    double adjust(AllocationMilestone item, double value);
}
