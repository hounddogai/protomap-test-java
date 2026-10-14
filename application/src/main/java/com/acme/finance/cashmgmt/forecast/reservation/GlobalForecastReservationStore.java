package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps global forecast reservations by code. */
public interface GlobalForecastReservationStore {
    Optional<GlobalForecastReservation> find(String code);

    void save(GlobalForecastReservation item);

    boolean remove(String code);

    List<GlobalForecastReservation> list();
}
