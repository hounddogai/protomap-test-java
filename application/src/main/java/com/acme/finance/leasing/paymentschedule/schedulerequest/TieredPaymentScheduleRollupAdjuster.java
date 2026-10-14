package com.acme.finance.leasing.paymentschedule.schedulerequest;

/** One step of the tiered payment schedule rollup calculation. */
public interface TieredPaymentScheduleRollupAdjuster {
    String describe();

    double adjust(TieredPaymentScheduleRollup item, double value);
}
