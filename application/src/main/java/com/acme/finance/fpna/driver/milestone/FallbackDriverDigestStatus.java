package com.acme.finance.fpna.driver.milestone;

/** Where a fallback driver digest is in its life cycle. */
public enum FallbackDriverDigestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackDriverDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
