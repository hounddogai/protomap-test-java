package com.acme.finance.leasing.paymentschedule.group;

/** One step of the legacy payment schedule reservation calculation. */
public interface LegacyPaymentScheduleReservationStep {
    String describe();

    double adjust(LegacyPaymentScheduleReservation item, double value);
}
