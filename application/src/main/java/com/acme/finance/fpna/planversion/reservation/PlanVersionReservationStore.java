package com.acme.finance.fpna.planversion.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps plan version reservations by code. */
public interface PlanVersionReservationStore {
    Optional<PlanVersionReservation> find(String code);

    void save(PlanVersionReservation item);

    boolean remove(String code);

    List<PlanVersionReservation> list();
}
