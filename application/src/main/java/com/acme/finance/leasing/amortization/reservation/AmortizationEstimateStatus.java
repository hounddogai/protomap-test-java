package com.acme.finance.leasing.amortization.reservation;

/** Where a amortization estimate is in its life cycle. */
public enum AmortizationEstimateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AmortizationEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
