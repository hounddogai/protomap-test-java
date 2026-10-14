package com.acme.finance.spendctl.vendorspend.spendmilestone;

/** One step of the default vendor spend group calculation. */
public interface DefaultVendorSpendGroupAdjuster {
    String describe();

    double adjust(DefaultVendorSpendGroup item, double value);
}
