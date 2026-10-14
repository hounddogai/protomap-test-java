package com.acme.finance.leasing.paymentschedule.baseline;

/** Where a primary payment schedule item is in its life cycle. */
public enum PrimaryPaymentScheduleItemStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryPaymentScheduleItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
