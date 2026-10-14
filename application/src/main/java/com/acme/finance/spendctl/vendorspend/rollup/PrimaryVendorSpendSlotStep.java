package com.acme.finance.spendctl.vendorspend.rollup;

/** One step of the primary vendor spend slot calculation. */
public interface PrimaryVendorSpendSlotStep {
    String describe();

    double adjust(PrimaryVendorSpendSlot item, double value);
}
