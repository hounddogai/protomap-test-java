package com.acme.finance.spendctl.purchasecard.schedule;

/** Where a purchase card rule is in its life cycle. */
public enum PurchaseCardRuleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PurchaseCardRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
