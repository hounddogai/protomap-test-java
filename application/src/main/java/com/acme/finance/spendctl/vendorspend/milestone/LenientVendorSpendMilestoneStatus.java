package com.acme.finance.spendctl.vendorspend.milestone;

/** Where a lenient vendor spend milestone is in its life cycle. */
public enum LenientVendorSpendMilestoneStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientVendorSpendMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
