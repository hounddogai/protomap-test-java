package com.acme.finance.leasing.rightofuse.exception;

/** One step of the lenient right of use slot calculation. */
public interface LenientRightOfUseSlotAdjuster {
    String describe();

    double adjust(LenientRightOfUseSlot item, double value);
}
