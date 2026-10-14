package com.acme.finance.investor.capitalcall.request;

import java.util.List;
import java.util.Optional;

/** Keeps global capital call reservations by code. */
public interface GlobalCapitalCallReservationStore {
    Optional<GlobalCapitalCallReservation> find(String code);

    void save(GlobalCapitalCallReservation item);

    boolean remove(String code);

    List<GlobalCapitalCallReservation> list();
}
