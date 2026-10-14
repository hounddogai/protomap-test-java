package com.acme.finance.investor.allocation.assignment;

/** One step of the allocation assignment calculation. */
public interface AllocationAssignmentAdjuster {
    String describe();

    double adjust(AllocationAssignment item, double value);
}
