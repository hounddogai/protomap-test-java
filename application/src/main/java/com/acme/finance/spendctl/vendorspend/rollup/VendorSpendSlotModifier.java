package com.acme.finance.spendctl.vendorspend.rollup;

/** One step of the vendor spend slot calculation. */
public interface VendorSpendSlotModifier {
    String describe();

    double adjust(VendorSpendSlot item, double value);
}
