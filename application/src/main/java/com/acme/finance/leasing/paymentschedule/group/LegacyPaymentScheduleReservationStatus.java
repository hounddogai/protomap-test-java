package com.acme.finance.leasing.paymentschedule.group;

/** Where a legacy payment schedule reservation is in its life cycle. */
public enum LegacyPaymentScheduleReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyPaymentScheduleReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
