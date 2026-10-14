package com.acme.finance.spendctl.purchasecard.policy;

/** Where a manual purchase card slot is in its life cycle. */
public enum ManualPurchaseCardSlotStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ManualPurchaseCardSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
