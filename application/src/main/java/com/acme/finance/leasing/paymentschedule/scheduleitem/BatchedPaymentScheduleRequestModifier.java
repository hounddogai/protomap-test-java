package com.acme.finance.leasing.paymentschedule.scheduleitem;

/** One step of the batched payment schedule request calculation. */
public interface BatchedPaymentScheduleRequestModifier {
    String describe();

    double adjust(BatchedPaymentScheduleRequest item, double value);
}
