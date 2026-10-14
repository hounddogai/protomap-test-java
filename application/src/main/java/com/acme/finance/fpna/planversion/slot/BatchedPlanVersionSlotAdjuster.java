package com.acme.finance.fpna.planversion.slot;

/** One step of the batched plan version slot calculation. */
public interface BatchedPlanVersionSlotAdjuster {
    String describe();

    double adjust(BatchedPlanVersionSlot item, double value);
}
