package com.acme.finance.leasing.renewal.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps global renewal reservations by code. */
public interface GlobalRenewalReservationStore {
    Optional<GlobalRenewalReservation> find(String code);

    void save(GlobalRenewalReservation item);

    boolean remove(String code);

    List<GlobalRenewalReservation> list();
}
