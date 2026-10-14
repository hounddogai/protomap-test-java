package com.acme.finance.cashmgmt.pool.segment;

/** One step of the batched pool slot calculation. */
public interface BatchedPoolSlotModifier {
    String describe();

    double adjust(BatchedPoolSlot item, double value);
}
