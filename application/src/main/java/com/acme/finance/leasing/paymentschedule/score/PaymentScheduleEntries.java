package com.acme.finance.leasing.paymentschedule.score;

public final class PaymentScheduleEntries {
    private PaymentScheduleEntries() {}

    /** Starts a payment schedule entry in status new. */
    public static PaymentScheduleEntry newPaymentScheduleEntry(String code, String name) {
        return new PaymentScheduleEntry(code, name, 0.0, 0.0, "", "", PaymentScheduleEntryStatus.NEW);
    }
}
