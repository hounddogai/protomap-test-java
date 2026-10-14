package com.acme.finance.investor.allocation.allocationassignment;

/** One step of the fallback allocation assignment calculation. */
public interface FallbackAllocationAssignmentFactor {
    String describe();

    double adjust(FallbackAllocationAssignment item, double value);
}
