package com.acme.finance.spendctl.purchasecard.cardmilestone;

/** Where a adaptive purchase card milestone is in its life cycle. */
public enum AdaptivePurchaseCardMilestoneStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptivePurchaseCardMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
