package com.acme.finance.spendctl.vendorspend.bundle;

/** One step of the global vendor spend bundle calculation. */
public interface GlobalVendorSpendBundleFactor {
    String describe();

    double adjust(GlobalVendorSpendBundle item, double value);
}
