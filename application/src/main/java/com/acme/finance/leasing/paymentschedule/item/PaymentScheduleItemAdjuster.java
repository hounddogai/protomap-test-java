package com.acme.finance.leasing.paymentschedule.item;

/** One step of the payment schedule item calculation. */
public interface PaymentScheduleItemAdjuster {
    String describe();

    double adjust(PaymentScheduleItem item, double value);
}
