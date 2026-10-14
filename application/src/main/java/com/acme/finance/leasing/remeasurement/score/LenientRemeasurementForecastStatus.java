package com.acme.finance.leasing.remeasurement.score;

/** Where a lenient remeasurement forecast is in its life cycle. */
public enum LenientRemeasurementForecastStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientRemeasurementForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
