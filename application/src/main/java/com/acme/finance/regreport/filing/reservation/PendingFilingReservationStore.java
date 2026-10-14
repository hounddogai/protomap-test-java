package com.acme.finance.regreport.filing.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps pending filing reservations by code. */
public interface PendingFilingReservationStore {
    Optional<PendingFilingReservation> find(String code);

    void save(PendingFilingReservation item);

    boolean remove(String code);

    List<PendingFilingReservation> list();
}
