package com.acme.finance.spendctl.vendorspend.spendmilestone;

/** One step of the vendor spend baseline calculation. */
public interface VendorSpendBaselineModifier {
    String describe();

    double adjust(VendorSpendBaseline item, double value);
}
