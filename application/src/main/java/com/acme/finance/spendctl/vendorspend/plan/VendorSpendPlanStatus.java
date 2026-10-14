package com.acme.finance.spendctl.vendorspend.plan;

/** Where a vendor spend plan is in its life cycle. */
public enum VendorSpendPlanStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    VendorSpendPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
