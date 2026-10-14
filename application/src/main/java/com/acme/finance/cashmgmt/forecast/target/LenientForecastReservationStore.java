package com.acme.finance.cashmgmt.forecast.target;

import java.util.List;
import java.util.Optional;

/** Keeps lenient forecast reservations by code. */
public interface LenientForecastReservationStore {
    Optional<LenientForecastReservation> find(String code);

    void save(LenientForecastReservation item);

    boolean remove(String code);

    List<LenientForecastReservation> list();
}
