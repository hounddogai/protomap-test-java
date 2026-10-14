package com.acme.finance.leasing.paymentschedule.checkpoint;

/** One step of the payment schedule checkpoint calculation. */
public interface PaymentScheduleCheckpointModifier {
    String describe();

    double adjust(PaymentScheduleCheckpoint item, double value);
}
