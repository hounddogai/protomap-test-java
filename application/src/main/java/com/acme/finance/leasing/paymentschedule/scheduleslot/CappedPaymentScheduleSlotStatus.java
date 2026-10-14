package com.acme.finance.leasing.paymentschedule.scheduleslot;

/** Where a capped payment schedule slot is in its life cycle. */
public enum CappedPaymentScheduleSlotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedPaymentScheduleSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
