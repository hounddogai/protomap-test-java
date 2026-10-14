package com.acme.finance.taxops.provision.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps provision reservations by code. */
public interface ProvisionReservationStore {
    Optional<ProvisionReservation> find(String code);

    void save(ProvisionReservation item);

    boolean remove(String code);

    List<ProvisionReservation> list();
}
