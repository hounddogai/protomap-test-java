package com.acme.finance.leasing.paymentschedule.checkpoint;

/** One step of the weighted payment schedule override calculation. */
public interface WeightedPaymentScheduleOverrideAdjuster {
    String describe();

    double adjust(WeightedPaymentScheduleOverride item, double value);
}
