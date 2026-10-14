package com.acme.finance.spendctl.vendorspend.plan;

/** One step of the lenient vendor spend baseline calculation. */
public interface LenientVendorSpendBaselineFactor {
    String describe();

    double adjust(LenientVendorSpendBaseline item, double value);
}
