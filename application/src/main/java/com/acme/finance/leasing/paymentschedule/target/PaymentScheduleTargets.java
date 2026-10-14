package com.acme.finance.leasing.paymentschedule.target;

public final class PaymentScheduleTargets {
    private PaymentScheduleTargets() {}

    /** Starts a payment schedule target in status requested. */
    public static PaymentScheduleTarget newPaymentScheduleTarget(String code, String label) {
        return new PaymentScheduleTarget(code, label, 0, 0.0, 0.0, "", false, PaymentScheduleTargetStatus.REQUESTED);
    }
}
