package com.acme.finance.spendctl.vendorspend.draft;

/** One step of the vendor spend draft calculation. */
public interface VendorSpendDraftStep {
    String describe();

    double adjust(VendorSpendDraft item, double value);
}
