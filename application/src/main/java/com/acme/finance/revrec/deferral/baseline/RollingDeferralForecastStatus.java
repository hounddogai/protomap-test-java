package com.acme.finance.revrec.deferral.baseline;

/** Where a rolling deferral forecast is in its life cycle. */
public enum RollingDeferralForecastStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RollingDeferralForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
