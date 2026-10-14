package com.acme.finance.leasing.paymentschedule.recorditem;

/** One step of the scheduled payment schedule record calculation. */
public interface ScheduledPaymentScheduleRecordStep {
    String describe();

    double adjust(ScheduledPaymentScheduleRecord item, double value);
}
