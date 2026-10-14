package com.acme.finance.investor.nav.digest;

/** Where a rolling nav digest is in its life cycle. */
public enum RollingNavDigestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingNavDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
