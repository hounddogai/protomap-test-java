package com.acme.finance.regreport.filing.summary;

import java.util.List;
import java.util.Optional;

/** Keeps filing reservations by code. */
public interface FilingReservationStore {
    Optional<FilingReservation> find(String code);

    void save(FilingReservation item);

    boolean remove(String code);

    List<FilingReservation> list();
}
