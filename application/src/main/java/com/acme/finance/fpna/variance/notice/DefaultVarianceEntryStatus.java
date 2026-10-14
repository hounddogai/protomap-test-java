package com.acme.finance.fpna.variance.notice;

/** Where a default variance entry is in its life cycle. */
public enum DefaultVarianceEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DefaultVarianceEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
