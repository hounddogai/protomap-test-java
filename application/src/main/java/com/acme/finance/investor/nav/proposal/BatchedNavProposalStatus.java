package com.acme.finance.investor.nav.proposal;

/** Where a batched nav proposal is in its life cycle. */
public enum BatchedNavProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedNavProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
