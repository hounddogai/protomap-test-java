package com.acme.finance.spendctl.vendorspend.budget;

/** Where a vendor spend budget is in its life cycle. */
public enum VendorSpendBudgetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    VendorSpendBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
