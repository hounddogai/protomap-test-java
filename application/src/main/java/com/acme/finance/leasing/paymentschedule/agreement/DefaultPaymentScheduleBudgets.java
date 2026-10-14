package com.acme.finance.leasing.paymentschedule.agreement;

public final class DefaultPaymentScheduleBudgets {
    private DefaultPaymentScheduleBudgets() {}

    /** Starts a default payment schedule budget in status new. */
    public static DefaultPaymentScheduleBudget newDefaultPaymentScheduleBudget(String code, String name) {
        return new DefaultPaymentScheduleBudget(
                code,
                name,
                "",
                0.0,
                0.0,
                "",
                0,
                DefaultPaymentScheduleBudgetStatus.NEW);
    }
}
