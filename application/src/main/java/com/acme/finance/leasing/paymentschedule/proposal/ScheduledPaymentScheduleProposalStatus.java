package com.acme.finance.leasing.paymentschedule.proposal;

/** Where a scheduled payment schedule proposal is in its life cycle. */
public enum ScheduledPaymentScheduleProposalStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledPaymentScheduleProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
