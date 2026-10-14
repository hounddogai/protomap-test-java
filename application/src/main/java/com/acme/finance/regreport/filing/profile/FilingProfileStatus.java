package com.acme.finance.regreport.filing.profile;

/** Where a filing profile is in its life cycle. */
public enum FilingProfileStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FilingProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
