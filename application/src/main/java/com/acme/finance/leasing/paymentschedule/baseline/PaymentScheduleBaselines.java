package com.acme.finance.leasing.paymentschedule.baseline;

public final class PaymentScheduleBaselines {
    private PaymentScheduleBaselines() {}

    /** Starts a payment schedule baseline in status idle. */
    public static PaymentScheduleBaseline newPaymentScheduleBaseline(String code, String name) {
        return new PaymentScheduleBaseline(code, name, "", 0.0, 0, PaymentScheduleBaselineStatus.IDLE);
    }
}
