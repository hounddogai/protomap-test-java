package com.acme.finance.investor.commitment.mapping;

/** Where a commitment quota is in its life cycle. */
public enum CommitmentQuotaStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CommitmentQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
