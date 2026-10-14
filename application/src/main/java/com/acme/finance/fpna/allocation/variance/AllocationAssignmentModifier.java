package com.acme.finance.fpna.allocation.variance;

/** One step of the allocation assignment calculation. */
public interface AllocationAssignmentModifier {
    String describe();

    double adjust(AllocationAssignment item, double value);
}
