package com.acme.finance.leasing.paymentschedule.window;

/** One step of the payment schedule milestone calculation. */
public interface PaymentScheduleMilestoneFactor {
    String describe();

    double adjust(PaymentScheduleMilestone item, double value);
}
