package com.acme.finance.leasing.paymentschedule.draft;

/** Where a rolling payment schedule override is in its life cycle. */
public enum RollingPaymentScheduleOverrideStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingPaymentScheduleOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
