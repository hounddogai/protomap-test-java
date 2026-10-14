package com.acme.finance.fpna.allocation.slot;

/** Where a allocation proposal is in its life cycle. */
public enum AllocationProposalStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AllocationProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
