package com.acme.finance.credit.covenant.target;

/** Where a covenant forecast is in its life cycle. */
public enum CovenantForecastStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CovenantForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
