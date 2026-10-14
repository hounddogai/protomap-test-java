package com.acme.finance.leasing.paymentschedule.request;

/** One step of the payment schedule budget calculation. */
public interface PaymentScheduleBudgetAdjuster {
    String describe();

    double adjust(PaymentScheduleBudget item, double value);
}
