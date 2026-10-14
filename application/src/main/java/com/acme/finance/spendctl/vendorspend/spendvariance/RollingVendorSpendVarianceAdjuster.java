package com.acme.finance.spendctl.vendorspend.spendvariance;

/** One step of the rolling vendor spend variance calculation. */
public interface RollingVendorSpendVarianceAdjuster {
    String describe();

    double adjust(RollingVendorSpendVariance item, double value);
}
