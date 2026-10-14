package com.acme.finance.fpna.allocation.request;

/** Where a pending allocation proposal is in its life cycle. */
public enum PendingAllocationProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingAllocationProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
