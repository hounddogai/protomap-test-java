package com.acme.finance.closeops.periodclose.rule;

/** Where a period close tier is in its life cycle. */
public enum PeriodCloseTierStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PeriodCloseTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
