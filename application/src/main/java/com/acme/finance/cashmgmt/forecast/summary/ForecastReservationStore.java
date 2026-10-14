package com.acme.finance.cashmgmt.forecast.summary;

import java.util.List;
import java.util.Optional;

/** Keeps forecast reservations by code. */
public interface ForecastReservationStore {
    Optional<ForecastReservation> find(String code);

    void save(ForecastReservation item);

    boolean remove(String code);

    List<ForecastReservation> list();
}
