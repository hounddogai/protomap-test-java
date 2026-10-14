package com.acme.finance.cashmgmt.sweep.forecast;

/** Where a sweep template is in its life cycle. */
public enum SweepTemplateStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SweepTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
