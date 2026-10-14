package com.acme.finance.leasing.amortization.baseline;

/** Where a adaptive amortization segment is in its life cycle. */
public enum AdaptiveAmortizationSegmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AdaptiveAmortizationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
