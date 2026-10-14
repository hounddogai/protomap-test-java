package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan reservations by code. */
public interface HeadcountPlanReservationStore {
    Optional<HeadcountPlanReservation> find(String code);

    void save(HeadcountPlanReservation item);

    boolean remove(String code);

    List<HeadcountPlanReservation> list();
}
