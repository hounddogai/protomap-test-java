package com.acme.finance.leasing.paymentschedule.baseline;

/** One step of the weighted payment schedule checkpoint calculation. */
public interface WeightedPaymentScheduleCheckpointModifier {
    String describe();

    double adjust(WeightedPaymentScheduleCheckpoint item, double value);
}
