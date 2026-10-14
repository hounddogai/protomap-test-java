package com.acme.finance.credit.exposure.threshold;

/** Where a exposure record is in its life cycle. */
public enum ExposureRecordStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ExposureRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
