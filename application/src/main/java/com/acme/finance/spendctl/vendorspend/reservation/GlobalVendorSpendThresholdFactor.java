package com.acme.finance.spendctl.vendorspend.reservation;

/** One step of the global vendor spend threshold calculation. */
public interface GlobalVendorSpendThresholdFactor {
    String describe();

    double adjust(GlobalVendorSpendThreshold item, double value);
}
