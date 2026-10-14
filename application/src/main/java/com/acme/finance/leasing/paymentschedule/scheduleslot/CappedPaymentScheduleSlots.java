package com.acme.finance.leasing.paymentschedule.scheduleslot;

public final class CappedPaymentScheduleSlots {
    private CappedPaymentScheduleSlots() {}

    /** Starts a capped payment schedule slot in status proposed. */
    public static CappedPaymentScheduleSlot newCappedPaymentScheduleSlot(String code, String name) {
        return new CappedPaymentScheduleSlot(code, name, "", 0.0, 0, CappedPaymentScheduleSlotStatus.PROPOSED);
    }
}
