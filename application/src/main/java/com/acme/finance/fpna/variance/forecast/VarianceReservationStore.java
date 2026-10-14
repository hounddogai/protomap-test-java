package com.acme.finance.fpna.variance.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps variance reservations by code. */
public interface VarianceReservationStore {
    Optional<VarianceReservation> find(String code);

    void save(VarianceReservation item);

    boolean remove(String code);

    List<VarianceReservation> list();
}
