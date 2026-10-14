package com.acme.finance.leasing.amortization.baseline;

/** Where a amortization adjustment is in its life cycle. */
public enum AmortizationAdjustmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AmortizationAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
