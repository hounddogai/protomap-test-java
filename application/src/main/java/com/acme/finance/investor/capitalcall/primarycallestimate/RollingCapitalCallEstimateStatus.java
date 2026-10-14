package com.acme.finance.investor.capitalcall.primarycallestimate;

/** Where a rolling capital call estimate is in its life cycle. */
public enum RollingCapitalCallEstimateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingCapitalCallEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
