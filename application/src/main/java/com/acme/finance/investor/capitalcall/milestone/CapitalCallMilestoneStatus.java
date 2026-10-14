package com.acme.finance.investor.capitalcall.milestone;

/** Where a capital call milestone is in its life cycle. */
public enum CapitalCallMilestoneStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CapitalCallMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
