package com.acme.finance.spendctl.vendorspend.schedule;

/** One step of the vendor spend variance calculation. */
public interface VendorSpendVarianceModifier {
    String describe();

    double adjust(VendorSpendVariance item, double value);
}
