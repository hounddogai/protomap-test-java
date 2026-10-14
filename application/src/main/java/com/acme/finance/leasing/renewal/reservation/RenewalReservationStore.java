package com.acme.finance.leasing.renewal.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps renewal reservations by code. */
public interface RenewalReservationStore {
    Optional<RenewalReservation> find(String code);

    void save(RenewalReservation item);

    boolean remove(String code);

    List<RenewalReservation> list();
}
