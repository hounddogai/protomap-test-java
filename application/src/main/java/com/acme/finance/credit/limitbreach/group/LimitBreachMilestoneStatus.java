package com.acme.finance.credit.limitbreach.group;

/** Where a limit breach milestone is in its life cycle. */
public enum LimitBreachMilestoneStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LimitBreachMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
