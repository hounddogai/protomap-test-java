package com.acme.finance.leasing.amortization.amortizationoverride;

/** Where a primary amortization override is in its life cycle. */
public enum PrimaryAmortizationOverrideStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryAmortizationOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
