package com.acme.finance.credit.limitbreach.snapshot;

/** Where a limit breach slot is in its life cycle. */
public enum LimitBreachSlotStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LimitBreachSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
