package com.acme.finance.credit.exposure.allocation;

/** Where a exposure exception is in its life cycle. */
public enum ExposureExceptionStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ExposureExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
