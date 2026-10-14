package com.acme.finance.spendctl.vendorspend.summary;

/** Where a capped vendor spend summary is in its life cycle. */
public enum CappedVendorSpendSummaryStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedVendorSpendSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
