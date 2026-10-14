package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

/** Where a limit breach tier is in its life cycle. */
public enum LimitBreachTierStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LimitBreachTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
