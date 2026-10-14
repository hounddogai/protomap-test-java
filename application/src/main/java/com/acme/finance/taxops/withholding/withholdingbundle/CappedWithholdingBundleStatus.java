package com.acme.finance.taxops.withholding.withholdingbundle;

/** Where a capped withholding bundle is in its life cycle. */
public enum CappedWithholdingBundleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedWithholdingBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
