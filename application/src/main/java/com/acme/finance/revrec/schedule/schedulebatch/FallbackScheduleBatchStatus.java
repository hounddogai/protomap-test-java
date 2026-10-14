package com.acme.finance.revrec.schedule.schedulebatch;

/** Where a fallback schedule batch is in its life cycle. */
public enum FallbackScheduleBatchStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackScheduleBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
