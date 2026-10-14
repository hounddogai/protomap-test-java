package com.acme.finance.leasing.paymentschedule.checkpoint;

/** Where a weighted payment schedule override is in its life cycle. */
public enum WeightedPaymentScheduleOverrideStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WeightedPaymentScheduleOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
