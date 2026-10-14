package com.acme.finance.leasing.paymentschedule.slot;

public final class PaymentScheduleRequests {
    private PaymentScheduleRequests() {}

    /** Starts a payment schedule request in status new. */
    public static PaymentScheduleRequest newPaymentScheduleRequest(String code, String label) {
        return new PaymentScheduleRequest(code, label, 0, 0.0, "", 0.0, "", 0.0, PaymentScheduleRequestStatus.NEW);
    }
}
