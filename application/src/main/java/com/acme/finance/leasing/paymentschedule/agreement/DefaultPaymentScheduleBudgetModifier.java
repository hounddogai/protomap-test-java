package com.acme.finance.leasing.paymentschedule.agreement;

/** One step of the default payment schedule budget calculation. */
public interface DefaultPaymentScheduleBudgetModifier {
    String describe();

    double adjust(DefaultPaymentScheduleBudget item, double value);
}
