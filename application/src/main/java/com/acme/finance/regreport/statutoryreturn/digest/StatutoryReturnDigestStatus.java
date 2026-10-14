package com.acme.finance.regreport.statutoryreturn.digest;

/** Where a statutory return digest is in its life cycle. */
public enum StatutoryReturnDigestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StatutoryReturnDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
