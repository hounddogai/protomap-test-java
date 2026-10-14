package com.acme.finance.credit.covenant.rule;

import java.util.List;
import java.util.Optional;

/** Keeps global covenant reservations by code. */
public interface GlobalCovenantReservationStore {
    Optional<GlobalCovenantReservation> find(String code);

    void save(GlobalCovenantReservation item);

    boolean remove(String code);

    List<GlobalCovenantReservation> list();
}
