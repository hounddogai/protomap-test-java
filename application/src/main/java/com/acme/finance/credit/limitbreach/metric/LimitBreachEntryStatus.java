package com.acme.finance.credit.limitbreach.metric;

/** Where a limit breach entry is in its life cycle. */
public enum LimitBreachEntryStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LimitBreachEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
