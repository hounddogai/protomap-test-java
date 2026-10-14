package com.acme.finance.credit.creditline.target;

/** Where a credit line metric is in its life cycle. */
public enum CreditLineMetricStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CreditLineMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
