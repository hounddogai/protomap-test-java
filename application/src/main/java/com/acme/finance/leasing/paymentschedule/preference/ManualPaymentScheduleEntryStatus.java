package com.acme.finance.leasing.paymentschedule.preference;

/** Where a manual payment schedule entry is in its life cycle. */
public enum ManualPaymentScheduleEntryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ManualPaymentScheduleEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
