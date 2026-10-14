package com.acme.finance.investor.capitalcall.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps capital call reservations by code. */
public interface CapitalCallReservationStore {
    Optional<CapitalCallReservation> find(String code);

    void save(CapitalCallReservation item);

    boolean remove(String code);

    List<CapitalCallReservation> list();
}
