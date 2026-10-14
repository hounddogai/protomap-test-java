package com.acme.finance.spendctl.vendorspend.rollup;

/** One step of the vendor spend override calculation. */
public interface VendorSpendOverrideModifier {
    String describe();

    double adjust(VendorSpendOverride item, double value);
}
