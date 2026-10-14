package com.acme.finance.leasing.paymentschedule.window;

/** One step of the global payment schedule score calculation. */
public interface GlobalPaymentScheduleScoreFactor {
    String describe();

    double adjust(GlobalPaymentScheduleScore item, double value);
}
