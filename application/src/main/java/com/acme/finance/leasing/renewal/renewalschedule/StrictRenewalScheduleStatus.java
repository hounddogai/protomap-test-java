package com.acme.finance.leasing.renewal.renewalschedule;

/** Where a strict renewal schedule is in its life cycle. */
public enum StrictRenewalScheduleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictRenewalScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
