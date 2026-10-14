package com.acme.finance.credit.exposure.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps exposure reservations by code. */
public interface ExposureReservationStore {
    Optional<ExposureReservation> find(String code);

    void save(ExposureReservation item);

    boolean remove(String code);

    List<ExposureReservation> list();
}
