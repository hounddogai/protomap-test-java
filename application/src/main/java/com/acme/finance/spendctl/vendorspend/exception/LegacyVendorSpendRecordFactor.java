package com.acme.finance.spendctl.vendorspend.exception;

/** One step of the legacy vendor spend record calculation. */
public interface LegacyVendorSpendRecordFactor {
    String describe();

    double adjust(LegacyVendorSpendRecord item, double value);
}
