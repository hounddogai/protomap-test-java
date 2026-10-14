package com.acme.finance.leasing.paymentschedule.draft;

/** One step of the rolling payment schedule override calculation. */
public interface RollingPaymentScheduleOverrideAdjuster {
    String describe();

    double adjust(RollingPaymentScheduleOverride item, double value);
}
