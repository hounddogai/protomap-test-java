package com.acme.finance.leasing.paymentschedule.scheduleitem;

/** Where a payment schedule proposal is in its life cycle. */
public enum PaymentScheduleProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PaymentScheduleProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
