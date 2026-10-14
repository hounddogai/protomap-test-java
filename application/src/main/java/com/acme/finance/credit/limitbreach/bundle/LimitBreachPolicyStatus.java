package com.acme.finance.credit.limitbreach.bundle;

/** Where a limit breach policy is in its life cycle. */
public enum LimitBreachPolicyStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LimitBreachPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
