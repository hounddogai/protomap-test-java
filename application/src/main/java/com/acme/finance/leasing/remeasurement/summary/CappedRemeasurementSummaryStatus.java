package com.acme.finance.leasing.remeasurement.summary;

/** Where a capped remeasurement summary is in its life cycle. */
public enum CappedRemeasurementSummaryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CappedRemeasurementSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
