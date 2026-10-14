package com.acme.finance.spendctl.vendorspend.summary;

/** Where a vendor spend assignment is in its life cycle. */
public enum VendorSpendAssignmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    VendorSpendAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
