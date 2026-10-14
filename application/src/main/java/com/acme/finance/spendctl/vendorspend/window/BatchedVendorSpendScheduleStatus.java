package com.acme.finance.spendctl.vendorspend.window;

/** Where a batched vendor spend schedule is in its life cycle. */
public enum BatchedVendorSpendScheduleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedVendorSpendScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
