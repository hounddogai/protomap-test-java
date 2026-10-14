package com.acme.finance.spendctl.vendorspend.request;

/** One step of the vendor spend request calculation. */
public interface VendorSpendRequestStep {
    String describe();

    double adjust(VendorSpendRequest item, double value);
}
