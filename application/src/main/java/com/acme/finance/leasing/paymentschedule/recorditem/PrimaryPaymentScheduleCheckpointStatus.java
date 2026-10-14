package com.acme.finance.leasing.paymentschedule.recorditem;

/** Where a primary payment schedule checkpoint is in its life cycle. */
public enum PrimaryPaymentScheduleCheckpointStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryPaymentScheduleCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
