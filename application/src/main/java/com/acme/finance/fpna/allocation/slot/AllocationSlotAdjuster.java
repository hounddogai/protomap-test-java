package com.acme.finance.fpna.allocation.slot;

/** One step of the allocation slot calculation. */
public interface AllocationSlotAdjuster {
    String describe();

    double adjust(AllocationSlot item, double value);
}
