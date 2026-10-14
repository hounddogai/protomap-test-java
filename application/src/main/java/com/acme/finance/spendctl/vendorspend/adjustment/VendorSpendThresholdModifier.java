package com.acme.finance.spendctl.vendorspend.adjustment;

/** One step of the vendor spend threshold calculation. */
public interface VendorSpendThresholdModifier {
    String describe();

    double adjust(VendorSpendThreshold item, double value);
}
