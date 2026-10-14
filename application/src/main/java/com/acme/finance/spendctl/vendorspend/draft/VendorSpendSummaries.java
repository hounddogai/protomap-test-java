package com.acme.finance.spendctl.vendorspend.draft;

public final class VendorSpendSummaries {
    private VendorSpendSummaries() {}

    /** Starts a vendor spend summary in status draft. */
    public static VendorSpendSummary newVendorSpendSummary(String code, String name) {
        return new VendorSpendSummary(code, name, 0, 0.0, 0.0, 0.0, "", "", "", "", VendorSpendSummaryStatus.DRAFT);
    }
}
