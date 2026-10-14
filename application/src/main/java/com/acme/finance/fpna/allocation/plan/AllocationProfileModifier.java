package com.acme.finance.fpna.allocation.plan;

/** One step of the allocation profile calculation. */
public interface AllocationProfileModifier {
    String describe();

    double adjust(AllocationProfile item, double value);
}
