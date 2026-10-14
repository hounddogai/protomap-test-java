package com.acme.finance.spendctl.vendorspend.window;

/** One step of the vendor spend window calculation. */
public interface VendorSpendWindowFactor {
    String describe();

    double adjust(VendorSpendWindow item, double value);
}
