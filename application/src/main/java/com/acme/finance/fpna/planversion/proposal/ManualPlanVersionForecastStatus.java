package com.acme.finance.fpna.planversion.proposal;

/** Where a manual plan version forecast is in its life cycle. */
public enum ManualPlanVersionForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualPlanVersionForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
