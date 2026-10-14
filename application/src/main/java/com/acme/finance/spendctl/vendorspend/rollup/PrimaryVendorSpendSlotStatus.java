package com.acme.finance.spendctl.vendorspend.rollup;

/** Where a primary vendor spend slot is in its life cycle. */
public enum PrimaryVendorSpendSlotStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PrimaryVendorSpendSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
