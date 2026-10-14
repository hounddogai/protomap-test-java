package com.acme.finance.revrec.schedule.allocation;

/** Where a schedule plan is in its life cycle. */
public enum SchedulePlanStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SchedulePlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
