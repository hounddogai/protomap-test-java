package com.acme.finance.revrec.contract.forecast;

/** Where a contract forecast is in its life cycle. */
public enum ContractForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ContractForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
