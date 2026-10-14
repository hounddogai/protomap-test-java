package com.acme.finance.investor.commitment.reservation;

/** One step of the commitment reservation calculation. */
public interface CommitmentReservationAdjuster {
    String describe();

    double adjust(CommitmentReservation item, double value);
}
