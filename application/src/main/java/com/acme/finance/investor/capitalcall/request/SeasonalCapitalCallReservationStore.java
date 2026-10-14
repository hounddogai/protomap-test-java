package com.acme.finance.investor.capitalcall.request;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal capital call reservations by code. */
public interface SeasonalCapitalCallReservationStore {
    Optional<SeasonalCapitalCallReservation> find(String code);

    void save(SeasonalCapitalCallReservation item);

    boolean remove(String code);

    List<SeasonalCapitalCallReservation> list();
}
