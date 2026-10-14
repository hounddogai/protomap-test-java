package com.acme.finance.closeops.journal.reservation;

public final class JournalReservations {
    private JournalReservations() {}

    /** Starts a journal reservation in status proposed. */
    public static JournalReservation newJournalReservation(String code, String title) {
        return new JournalReservation(code, title, 0, "", 0, "", 0.0, 0, 0, "", JournalReservationStatus.PROPOSED);
    }
}
