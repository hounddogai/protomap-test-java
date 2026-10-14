package com.acme.finance.fpna.driver.driverrule;

/** Where a fallback driver baseline is in its life cycle. */
public enum FallbackDriverBaselineStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    FallbackDriverBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
