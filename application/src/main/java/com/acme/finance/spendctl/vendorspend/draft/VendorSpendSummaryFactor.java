package com.acme.finance.spendctl.vendorspend.draft;

/** One step of the vendor spend summary calculation. */
public interface VendorSpendSummaryFactor {
    String describe();

    double adjust(VendorSpendSummary item, double value);
}
