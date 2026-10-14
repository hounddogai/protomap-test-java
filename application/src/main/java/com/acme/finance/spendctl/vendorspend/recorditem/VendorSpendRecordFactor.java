package com.acme.finance.spendctl.vendorspend.recorditem;

/** One step of the vendor spend record calculation. */
public interface VendorSpendRecordFactor {
    String describe();

    double adjust(VendorSpendRecord item, double value);
}
