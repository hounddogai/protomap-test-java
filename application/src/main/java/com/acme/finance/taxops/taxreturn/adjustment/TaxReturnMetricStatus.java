package com.acme.finance.taxops.taxreturn.adjustment;

/** Where a tax return metric is in its life cycle. */
public enum TaxReturnMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxReturnMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
