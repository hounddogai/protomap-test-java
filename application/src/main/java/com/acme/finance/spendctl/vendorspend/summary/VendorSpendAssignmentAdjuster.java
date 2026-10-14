package com.acme.finance.spendctl.vendorspend.summary;

/** One step of the vendor spend assignment calculation. */
public interface VendorSpendAssignmentAdjuster {
    String describe();

    double adjust(VendorSpendAssignment item, double value);
}
