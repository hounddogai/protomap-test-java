package com.acme.finance.credit.exposure.exposuresegment;

/** Where a global exposure entry is in its life cycle. */
public enum GlobalExposureEntryStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalExposureEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
