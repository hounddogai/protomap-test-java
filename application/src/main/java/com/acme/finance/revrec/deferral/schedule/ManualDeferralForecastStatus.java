package com.acme.finance.revrec.deferral.schedule;

/** Where a manual deferral forecast is in its life cycle. */
public enum ManualDeferralForecastStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualDeferralForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
