package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps weighted forecast reservations by code. */
public interface WeightedForecastReservationStore {
    Optional<WeightedForecastReservation> find(String code);

    void save(WeightedForecastReservation item);

    boolean remove(String code);

    List<WeightedForecastReservation> list();
}
