package com.acme.finance.regreport.statutoryreturn.threshold;

/** Where a statutory return segment is in its life cycle. */
public enum StatutoryReturnSegmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StatutoryReturnSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
