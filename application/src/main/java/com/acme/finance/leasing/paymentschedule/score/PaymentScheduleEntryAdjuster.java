package com.acme.finance.leasing.paymentschedule.score;

/** One step of the payment schedule entry calculation. */
public interface PaymentScheduleEntryAdjuster {
    String describe();

    double adjust(PaymentScheduleEntry item, double value);
}
