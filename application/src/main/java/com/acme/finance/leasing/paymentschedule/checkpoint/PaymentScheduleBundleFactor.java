package com.acme.finance.leasing.paymentschedule.checkpoint;

/** One step of the payment schedule bundle calculation. */
public interface PaymentScheduleBundleFactor {
    String describe();

    double adjust(PaymentScheduleBundle item, double value);
}
