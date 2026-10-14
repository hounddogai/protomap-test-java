package com.acme.finance.closeops.elimination.eliminationpolicy;

/** Where a batched elimination policy is in its life cycle. */
public enum BatchedEliminationPolicyStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedEliminationPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
