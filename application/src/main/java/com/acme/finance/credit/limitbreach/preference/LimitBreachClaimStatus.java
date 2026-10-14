package com.acme.finance.credit.limitbreach.preference;

/** Where a limit breach claim is in its life cycle. */
public enum LimitBreachClaimStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LimitBreachClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
