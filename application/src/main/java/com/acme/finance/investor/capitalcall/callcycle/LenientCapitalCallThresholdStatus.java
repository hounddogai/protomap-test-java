package com.acme.finance.investor.capitalcall.callcycle;

/** Where a lenient capital call threshold is in its life cycle. */
public enum LenientCapitalCallThresholdStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientCapitalCallThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
