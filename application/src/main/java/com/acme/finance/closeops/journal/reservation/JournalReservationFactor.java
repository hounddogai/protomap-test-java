package com.acme.finance.closeops.journal.reservation;

/** One step of the journal reservation calculation. */
public interface JournalReservationFactor {
    String describe();

    double adjust(JournalReservation item, double value);
}
