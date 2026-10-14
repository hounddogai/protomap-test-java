package com.acme.finance.investor.commitment.digest;

/** Where a commitment variance is in its life cycle. */
public enum CommitmentVarianceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CommitmentVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
