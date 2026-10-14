package com.acme.finance.investor.fund.proposal;

/** Where a rolling fund window is in its life cycle. */
public enum RollingFundWindowStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingFundWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
