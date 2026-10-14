package com.acme.finance.fpna.driver.driveragreement;

/** Where a rolling driver summary is in its life cycle. */
public enum RollingDriverSummaryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingDriverSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
