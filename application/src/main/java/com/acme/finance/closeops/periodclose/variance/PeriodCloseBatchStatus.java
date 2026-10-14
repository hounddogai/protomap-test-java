package com.acme.finance.closeops.periodclose.variance;

/** Where a period close batch is in its life cycle. */
public enum PeriodCloseBatchStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PeriodCloseBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
