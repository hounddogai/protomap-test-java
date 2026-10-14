package com.acme.finance.spendctl.vendorspend.spendvariance;

/** Where a vendor spend rule is in its life cycle. */
public enum VendorSpendRuleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    VendorSpendRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
