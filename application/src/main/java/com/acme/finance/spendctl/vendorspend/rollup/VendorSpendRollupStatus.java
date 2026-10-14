package com.acme.finance.spendctl.vendorspend.rollup;

/** Where a vendor spend rollup is in its life cycle. */
public enum VendorSpendRollupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    VendorSpendRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
