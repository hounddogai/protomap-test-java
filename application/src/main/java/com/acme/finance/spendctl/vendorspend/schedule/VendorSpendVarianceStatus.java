package com.acme.finance.spendctl.vendorspend.schedule;

/** Where a vendor spend variance is in its life cycle. */
public enum VendorSpendVarianceStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    VendorSpendVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
