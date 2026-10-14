package com.acme.finance.cashmgmt.cashposition.positionquota;

/** Where a rolling cash position forecast is in its life cycle. */
public enum RollingCashPositionForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingCashPositionForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
