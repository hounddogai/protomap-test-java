package com.acme.finance.leasing.amortization.cycle;

/** Where a amortization cycle is in its life cycle. */
public enum AmortizationCycleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AmortizationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
