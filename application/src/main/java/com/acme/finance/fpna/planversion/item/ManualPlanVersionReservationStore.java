package com.acme.finance.fpna.planversion.item;

import java.util.List;
import java.util.Optional;

/** Keeps manual plan version reservations by code. */
public interface ManualPlanVersionReservationStore {
    Optional<ManualPlanVersionReservation> find(String code);

    void save(ManualPlanVersionReservation item);

    boolean remove(String code);

    List<ManualPlanVersionReservation> list();
}
