package com.acme.finance.credit.limitbreach.breachagreement;

/** Where a limit breach forecast is in its life cycle. */
public enum LimitBreachForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LimitBreachForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
