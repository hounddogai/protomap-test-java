package com.acme.finance.revrec.schedule.rule;

/** Where a adaptive schedule policy is in its life cycle. */
public enum AdaptiveSchedulePolicyStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AdaptiveSchedulePolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
