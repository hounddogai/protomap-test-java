package com.acme.finance.spendctl.vendorspend.draft;

/** Where a vendor spend summary is in its life cycle. */
public enum VendorSpendSummaryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    VendorSpendSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
