package com.acme.finance.fpna.variance.baseline;

/** Where a variance baseline is in its life cycle. */
public enum VarianceBaselineStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    VarianceBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
