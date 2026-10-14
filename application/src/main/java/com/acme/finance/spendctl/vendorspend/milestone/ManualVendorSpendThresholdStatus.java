package com.acme.finance.spendctl.vendorspend.milestone;

/** Where a manual vendor spend threshold is in its life cycle. */
public enum ManualVendorSpendThresholdStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualVendorSpendThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
