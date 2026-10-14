package com.acme.finance.spendctl.purchasecard.milestone;

/** Where a regional purchase card milestone is in its life cycle. */
public enum RegionalPurchaseCardMilestoneStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RegionalPurchaseCardMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
