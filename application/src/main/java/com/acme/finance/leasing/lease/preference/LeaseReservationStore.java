package com.acme.finance.leasing.lease.preference;

import java.util.List;
import java.util.Optional;

/** Keeps lease reservations by code. */
public interface LeaseReservationStore {
    Optional<LeaseReservation> find(String code);

    void save(LeaseReservation item);

    boolean remove(String code);

    List<LeaseReservation> list();
}
