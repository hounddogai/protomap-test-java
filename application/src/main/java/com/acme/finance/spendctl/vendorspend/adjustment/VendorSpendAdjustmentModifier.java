package com.acme.finance.spendctl.vendorspend.adjustment;

/** One step of the vendor spend adjustment calculation. */
public interface VendorSpendAdjustmentModifier {
    String describe();

    double adjust(VendorSpendAdjustment item, double value);
}
