package com.acme.finance.regreport.statutoryreturn.entry;

/** Where a statutory return profile is in its life cycle. */
public enum StatutoryReturnProfileStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StatutoryReturnProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
