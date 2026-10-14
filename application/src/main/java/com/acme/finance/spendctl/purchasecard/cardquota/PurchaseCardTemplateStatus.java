package com.acme.finance.spendctl.purchasecard.cardquota;

/** Where a purchase card template is in its life cycle. */
public enum PurchaseCardTemplateStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PurchaseCardTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
