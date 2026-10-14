package com.acme.finance.credit.exposure.manifest;

/** Where a manual exposure threshold is in its life cycle. */
public enum ManualExposureThresholdStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ManualExposureThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
