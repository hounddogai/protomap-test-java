package com.acme.finance.leasing.paymentschedule.recorditem;

/** Where a regional payment schedule proposal is in its life cycle. */
public enum RegionalPaymentScheduleProposalStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalPaymentScheduleProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
