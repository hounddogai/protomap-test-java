package com.acme.finance.cashmgmt.pool.score;

import java.util.List;
import java.util.Optional;

/** Keeps pool reservations by code. */
public interface PoolReservationStore {
    Optional<PoolReservation> find(String code);

    void save(PoolReservation item);

    boolean remove(String code);

    List<PoolReservation> list();
}
