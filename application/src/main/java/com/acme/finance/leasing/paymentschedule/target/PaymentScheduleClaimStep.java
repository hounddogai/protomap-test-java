package com.acme.finance.leasing.paymentschedule.target;

/** One step of the payment schedule claim calculation. */
public interface PaymentScheduleClaimStep {
    String describe();

    double adjust(PaymentScheduleClaim item, double value);
}
