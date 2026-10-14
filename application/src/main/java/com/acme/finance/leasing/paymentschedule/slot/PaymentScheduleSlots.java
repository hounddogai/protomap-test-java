package com.acme.finance.leasing.paymentschedule.slot;

public final class PaymentScheduleSlots {
    private PaymentScheduleSlots() {}

    /** Starts a payment schedule slot in status requested. */
    public static PaymentScheduleSlot newPaymentScheduleSlot(String code, String name) {
        return new PaymentScheduleSlot(code, name, 0.0, "", 0.0, "", 0, "", PaymentScheduleSlotStatus.REQUESTED);
    }
}
