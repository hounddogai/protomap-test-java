package com.acme.finance.revrec.performanceobligation.allocation;

/** Where a batched performance obligation exception is in its life cycle. */
public enum BatchedPerformanceObligationExceptionStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedPerformanceObligationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
