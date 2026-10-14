package com.acme.finance.spendctl.vendorspend.reservation;

/** Where a global vendor spend threshold is in its life cycle. */
public enum GlobalVendorSpendThresholdStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalVendorSpendThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
