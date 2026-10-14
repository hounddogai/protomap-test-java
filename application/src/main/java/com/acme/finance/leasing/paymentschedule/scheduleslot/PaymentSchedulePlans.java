package com.acme.finance.leasing.paymentschedule.scheduleslot;

public final class PaymentSchedulePlans {
    private PaymentSchedulePlans() {}

    /** Starts a payment schedule plan in status draft. */
    public static PaymentSchedulePlan newPaymentSchedulePlan(String code, String name) {
        return new PaymentSchedulePlan(code, name, 0.0, 0.0, 0.0, 0, "", 0, PaymentSchedulePlanStatus.DRAFT);
    }
}
