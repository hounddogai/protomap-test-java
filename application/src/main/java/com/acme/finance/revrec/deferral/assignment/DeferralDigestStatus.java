package com.acme.finance.revrec.deferral.assignment;

/** Where a deferral digest is in its life cycle. */
public enum DeferralDigestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DeferralDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
