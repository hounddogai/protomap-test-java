package com.acme.finance.investor.commitment.proposal;

/** Where a adaptive commitment proposal is in its life cycle. */
public enum AdaptiveCommitmentProposalStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptiveCommitmentProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
