package com.acme.finance.revrec.deferral.reservation;

/** One step of the deferral reservation calculation. */
public interface DeferralReservationStep {
    String describe();

    double adjust(DeferralReservation item, double value);
}
