package com.acme.finance.spendctl.vendorspend.reservation;

/** One step of the primary vendor spend rollup calculation. */
public interface PrimaryVendorSpendRollupFactor {
    String describe();

    double adjust(PrimaryVendorSpendRollup item, double value);
}
