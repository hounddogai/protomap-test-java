package com.acme.finance.leasing.rightofuse.tier;

/** One step of the right of use slot calculation. */
public interface RightOfUseSlotFactor {
    String describe();

    double adjust(RightOfUseSlot item, double value);
}
