package com.acme.finance.leasing.renewal.reservation;

/** One step of the global renewal reservation calculation. */
public interface GlobalRenewalReservationAdjuster {
    String describe();

    double adjust(GlobalRenewalReservation item, double value);
}
