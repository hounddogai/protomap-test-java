package com.acme.finance.investor.commitment.reservation;

/** Where a global commitment proposal is in its life cycle. */
public enum GlobalCommitmentProposalStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    GlobalCommitmentProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
