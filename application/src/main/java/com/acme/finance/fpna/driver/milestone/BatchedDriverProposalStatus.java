package com.acme.finance.fpna.driver.milestone;

/** Where a batched driver proposal is in its life cycle. */
public enum BatchedDriverProposalStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedDriverProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
