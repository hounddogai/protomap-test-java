package com.acme.finance.leasing.paymentschedule.manifest;

/** One step of the batched payment schedule reservation calculation. */
public interface BatchedPaymentScheduleReservationAdjuster {
    String describe();

    double adjust(BatchedPaymentScheduleReservation item, double value);
}
