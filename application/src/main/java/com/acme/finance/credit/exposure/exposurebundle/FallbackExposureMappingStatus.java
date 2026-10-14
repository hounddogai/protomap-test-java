package com.acme.finance.credit.exposure.exposurebundle;

/** Where a fallback exposure mapping is in its life cycle. */
public enum FallbackExposureMappingStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackExposureMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
