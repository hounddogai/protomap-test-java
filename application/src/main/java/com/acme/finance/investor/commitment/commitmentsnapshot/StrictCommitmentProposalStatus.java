package com.acme.finance.investor.commitment.commitmentsnapshot;

/** Where a strict commitment proposal is in its life cycle. */
public enum StrictCommitmentProposalStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StrictCommitmentProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
