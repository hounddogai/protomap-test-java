package com.acme.finance.leasing.paymentschedule.policy;

/** One step of the payment schedule estimate calculation. */
public interface PaymentScheduleEstimateFactor {
    String describe();

    double adjust(PaymentScheduleEstimate item, double value);
}
