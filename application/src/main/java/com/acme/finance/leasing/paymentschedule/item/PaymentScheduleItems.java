package com.acme.finance.leasing.paymentschedule.item;

public final class PaymentScheduleItems {
    private PaymentScheduleItems() {}

    /** Starts a payment schedule item in status requested. */
    public static PaymentScheduleItem newPaymentScheduleItem(String code, String name) {
        return new PaymentScheduleItem(code, name, "", 0, "", 0.0, 0.0, 0, 0.0, 0, PaymentScheduleItemStatus.REQUESTED);
    }
}
