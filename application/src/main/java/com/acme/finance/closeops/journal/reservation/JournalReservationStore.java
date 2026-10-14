package com.acme.finance.closeops.journal.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps journal reservations by code. */
public interface JournalReservationStore {
    Optional<JournalReservation> find(String code);

    void save(JournalReservation item);

    boolean remove(String code);

    List<JournalReservation> list();
}
