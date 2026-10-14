package com.acme.finance.revrec.performanceobligation.allocation;

/** Where a performance obligation allocation is in its life cycle. */
public enum PerformanceObligationAllocationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PerformanceObligationAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
