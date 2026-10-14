package com.acme.finance.leasing.paymentschedule.score;

/** One step of the payment schedule reservation calculation. */
public interface PaymentScheduleReservationStep {
    String describe();

    double adjust(PaymentScheduleReservation item, double value);
}
