package com.acme.finance.leasing.amortization.overrideitem;

/** Where a amortization override is in its life cycle. */
public enum AmortizationOverrideStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AmortizationOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
