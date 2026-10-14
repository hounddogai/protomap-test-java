package com.acme.finance.spendctl.vendorspend.adjustment;

/** Where a vendor spend threshold is in its life cycle. */
public enum VendorSpendThresholdStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    VendorSpendThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
