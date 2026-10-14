package com.acme.finance.leasing.paymentschedule.manifest;

/** One step of the pending payment schedule target calculation. */
public interface PendingPaymentScheduleTargetModifier {
    String describe();

    double adjust(PendingPaymentScheduleTarget item, double value);
}
