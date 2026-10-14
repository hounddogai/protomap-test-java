package com.acme.finance.leasing.rightofuse.draft;

/** One step of the batched right of use draft calculation. */
public interface BatchedRightOfUseDraftAdjuster {
    String describe();

    double adjust(BatchedRightOfUseDraft item, double value);
}
