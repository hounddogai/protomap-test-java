package com.acme.finance.credit.creditline.notice;

/** Where a pending credit line milestone is in its life cycle. */
public enum PendingCreditLineMilestoneStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PendingCreditLineMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
