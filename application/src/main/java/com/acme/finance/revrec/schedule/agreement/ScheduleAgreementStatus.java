package com.acme.finance.revrec.schedule.agreement;

/** Where a schedule agreement is in its life cycle. */
public enum ScheduleAgreementStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduleAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
