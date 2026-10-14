package com.acme.finance.taxops.filing.allocation;

/** Where a capped filing allocation is in its life cycle. */
public enum CappedFilingAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedFilingAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
