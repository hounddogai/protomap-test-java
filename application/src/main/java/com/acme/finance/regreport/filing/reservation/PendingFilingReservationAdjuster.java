package com.acme.finance.regreport.filing.reservation;

/** One step of the pending filing reservation calculation. */
public interface PendingFilingReservationAdjuster {
    String describe();

    double adjust(PendingFilingReservation item, double value);
}
