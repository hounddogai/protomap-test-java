package com.acme.finance.leasing.paymentschedule.schedulerequest;

public final class PaymentScheduleCycles {
    private PaymentScheduleCycles() {}

    /** Starts a payment schedule cycle in status proposed. */
    public static PaymentScheduleCycle newPaymentScheduleCycle(String code, String title) {
        return new PaymentScheduleCycle(code, title, 0, 0, 0, 0.0, 0.0, PaymentScheduleCycleStatus.PROPOSED);
    }
}
