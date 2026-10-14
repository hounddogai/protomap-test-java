package com.acme.finance.leasing.rightofuse.allocation;

/** One step of the weighted right of use draft calculation. */
public interface WeightedRightOfUseDraftFactor {
    String describe();

    double adjust(WeightedRightOfUseDraft item, double value);
}
