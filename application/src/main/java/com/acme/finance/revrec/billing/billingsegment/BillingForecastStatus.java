package com.acme.finance.revrec.billing.billingsegment;

/** Where a billing forecast is in its life cycle. */
public enum BillingForecastStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BillingForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
