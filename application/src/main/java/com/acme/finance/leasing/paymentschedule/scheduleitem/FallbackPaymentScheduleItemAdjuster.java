package com.acme.finance.leasing.paymentschedule.scheduleitem;

/** One step of the fallback payment schedule item calculation. */
public interface FallbackPaymentScheduleItemAdjuster {
    String describe();

    double adjust(FallbackPaymentScheduleItem item, double value);
}
