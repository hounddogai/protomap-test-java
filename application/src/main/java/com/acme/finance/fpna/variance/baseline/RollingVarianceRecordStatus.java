package com.acme.finance.fpna.variance.baseline;

/** Where a rolling variance record is in its life cycle. */
public enum RollingVarianceRecordStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingVarianceRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
