package com.acme.finance.fpna.variance.recorditem;

/** Where a variance record is in its life cycle. */
public enum VarianceRecordStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    VarianceRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
