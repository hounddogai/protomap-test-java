package com.acme.finance.leasing.paymentschedule.scheduleslot;

/** One step of the payment schedule exception calculation. */
public interface PaymentScheduleExceptionStep {
    String describe();

    double adjust(PaymentScheduleException item, double value);
}
