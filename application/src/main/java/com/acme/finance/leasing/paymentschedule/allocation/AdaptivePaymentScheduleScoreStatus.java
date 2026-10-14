package com.acme.finance.leasing.paymentschedule.allocation;

/** Where a adaptive payment schedule score is in its life cycle. */
public enum AdaptivePaymentScheduleScoreStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptivePaymentScheduleScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
