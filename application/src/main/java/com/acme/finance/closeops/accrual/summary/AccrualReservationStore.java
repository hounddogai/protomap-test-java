package com.acme.finance.closeops.accrual.summary;

import java.util.List;
import java.util.Optional;

/** Keeps accrual reservations by code. */
public interface AccrualReservationStore {
    Optional<AccrualReservation> find(String code);

    void save(AccrualReservation item);

    boolean remove(String code);

    List<AccrualReservation> list();
}
