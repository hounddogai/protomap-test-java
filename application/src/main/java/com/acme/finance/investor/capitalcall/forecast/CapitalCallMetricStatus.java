package com.acme.finance.investor.capitalcall.forecast;

/** Where a capital call metric is in its life cycle. */
public enum CapitalCallMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CapitalCallMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
