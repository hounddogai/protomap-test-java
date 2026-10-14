package com.acme.finance.fpna.allocation.bundle;

/** One step of the batched allocation entry calculation. */
public interface BatchedAllocationEntryModifier {
    String describe();

    double adjust(BatchedAllocationEntry item, double value);
}
