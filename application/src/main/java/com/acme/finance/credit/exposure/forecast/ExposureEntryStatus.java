package com.acme.finance.credit.exposure.forecast;

/** Where a exposure entry is in its life cycle. */
public enum ExposureEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ExposureEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
