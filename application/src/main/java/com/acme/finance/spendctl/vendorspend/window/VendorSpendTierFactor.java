package com.acme.finance.spendctl.vendorspend.window;

/** One step of the vendor spend tier calculation. */
public interface VendorSpendTierFactor {
    String describe();

    double adjust(VendorSpendTier item, double value);
}
