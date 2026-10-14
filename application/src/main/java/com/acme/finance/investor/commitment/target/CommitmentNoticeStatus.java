package com.acme.finance.investor.commitment.target;

/** Where a commitment notice is in its life cycle. */
public enum CommitmentNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CommitmentNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
