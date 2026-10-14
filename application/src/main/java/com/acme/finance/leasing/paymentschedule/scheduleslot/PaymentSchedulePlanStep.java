package com.acme.finance.leasing.paymentschedule.scheduleslot;

/** One step of the payment schedule plan calculation. */
public interface PaymentSchedulePlanStep {
    String describe();

    double adjust(PaymentSchedulePlan item, double value);
}
