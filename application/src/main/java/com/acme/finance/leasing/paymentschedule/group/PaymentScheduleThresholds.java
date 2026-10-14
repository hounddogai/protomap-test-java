package com.acme.finance.leasing.paymentschedule.group;

public final class PaymentScheduleThresholds {
    private PaymentScheduleThresholds() {}

    /** Starts a payment schedule threshold in status idle. */
    public static PaymentScheduleThreshold newPaymentScheduleThreshold(String code, String title) {
        return new PaymentScheduleThreshold(code, title, 0.0, "", 0, 0.0, PaymentScheduleThresholdStatus.IDLE);
    }
}
