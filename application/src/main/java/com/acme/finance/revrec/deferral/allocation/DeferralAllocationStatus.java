package com.acme.finance.revrec.deferral.allocation;

/** Where a deferral allocation is in its life cycle. */
public enum DeferralAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DeferralAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
