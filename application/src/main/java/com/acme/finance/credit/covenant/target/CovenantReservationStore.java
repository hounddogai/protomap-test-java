package com.acme.finance.credit.covenant.target;

import java.util.List;
import java.util.Optional;

/** Keeps covenant reservations by code. */
public interface CovenantReservationStore {
    Optional<CovenantReservation> find(String code);

    void save(CovenantReservation item);

    boolean remove(String code);

    List<CovenantReservation> list();
}
