package com.acme.finance.spendctl.vendorspend.plan;

/** Where a lenient vendor spend baseline is in its life cycle. */
public enum LenientVendorSpendBaselineStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientVendorSpendBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
