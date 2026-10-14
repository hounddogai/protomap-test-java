package com.acme.finance.spendctl.vendorspend.digest;

/** Where a batched vendor spend override is in its life cycle. */
public enum BatchedVendorSpendOverrideStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedVendorSpendOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
