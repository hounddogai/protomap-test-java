package com.acme.finance.spendctl.vendorspend.milestone;

/** One step of the tiered vendor spend threshold calculation. */
public interface TieredVendorSpendThresholdAdjuster {
    String describe();

    double adjust(TieredVendorSpendThreshold item, double value);
}
