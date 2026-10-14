package com.acme.finance.credit.exposure.claim;

/** Where a exposure metric is in its life cycle. */
public enum ExposureMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ExposureMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
