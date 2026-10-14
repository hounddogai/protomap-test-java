package com.acme.finance.leasing.paymentschedule.request;

public final class PaymentScheduleBudgets {
    private PaymentScheduleBudgets() {}

    /** Starts a payment schedule budget in status proposed. */
    public static PaymentScheduleBudget newPaymentScheduleBudget(String code, String title) {
        return new PaymentScheduleBudget(
                code,
                title,
                "",
                "",
                0,
                0.0,
                "",
                0,
                "",
                0,
                PaymentScheduleBudgetStatus.PROPOSED);
    }
}
