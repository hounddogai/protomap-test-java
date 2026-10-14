package com.acme.finance.leasing.paymentschedule.proposal;

/** One step of the primary payment schedule rollup calculation. */
public interface PrimaryPaymentScheduleRollupAdjuster {
    String describe();

    double adjust(PrimaryPaymentScheduleRollup item, double value);
}
