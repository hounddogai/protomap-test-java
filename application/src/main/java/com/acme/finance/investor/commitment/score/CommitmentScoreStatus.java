package com.acme.finance.investor.commitment.score;

/** Where a commitment score is in its life cycle. */
public enum CommitmentScoreStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CommitmentScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
