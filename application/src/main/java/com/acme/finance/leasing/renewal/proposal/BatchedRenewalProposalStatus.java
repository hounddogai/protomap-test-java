package com.acme.finance.leasing.renewal.proposal;

/** Where a batched renewal proposal is in its life cycle. */
public enum BatchedRenewalProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedRenewalProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
