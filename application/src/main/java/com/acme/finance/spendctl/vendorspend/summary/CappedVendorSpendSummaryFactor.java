package com.acme.finance.spendctl.vendorspend.summary;

/** One step of the capped vendor spend summary calculation. */
public interface CappedVendorSpendSummaryFactor {
    String describe();

    double adjust(CappedVendorSpendSummary item, double value);
}
