package com.acme.finance.leasing.paymentschedule.window;

/** Where a global payment schedule score is in its life cycle. */
public enum GlobalPaymentScheduleScoreStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalPaymentScheduleScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
