package com.acme.finance.spendctl.vendorspend.bundle;

/** One step of the vendor spend profile calculation. */
public interface VendorSpendProfileAdjuster {
    String describe();

    double adjust(VendorSpendProfile item, double value);
}
