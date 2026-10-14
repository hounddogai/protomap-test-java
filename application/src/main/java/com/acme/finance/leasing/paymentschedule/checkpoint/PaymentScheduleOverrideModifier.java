package com.acme.finance.leasing.paymentschedule.checkpoint;

/** One step of the payment schedule override calculation. */
public interface PaymentScheduleOverrideModifier {
    String describe();

    double adjust(PaymentScheduleOverride item, double value);
}
