package com.acme.finance.investor.commitment.audit;

/** Where a commitment claim is in its life cycle. */
public enum CommitmentClaimStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CommitmentClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
