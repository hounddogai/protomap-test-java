package com.acme.finance.regreport.filing.profile;

/** Where a filing override is in its life cycle. */
public enum FilingOverrideStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FilingOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
