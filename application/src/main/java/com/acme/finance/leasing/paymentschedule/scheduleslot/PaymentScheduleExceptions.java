package com.acme.finance.leasing.paymentschedule.scheduleslot;

public final class PaymentScheduleExceptions {
    private PaymentScheduleExceptions() {}

    /** Starts a payment schedule exception in status draft. */
    public static PaymentScheduleException newPaymentScheduleException(String code, String title) {
        return new PaymentScheduleException(
                code,
                title,
                "",
                0.0,
                0,
                0.0,
                "",
                0.0,
                0.0,
                "",
                PaymentScheduleExceptionStatus.DRAFT);
    }
}
