package com.acme.finance.fpna.scenario.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps pending scenario reservations by code. */
public interface PendingScenarioReservationStore {
    Optional<PendingScenarioReservation> find(String code);

    void save(PendingScenarioReservation item);

    boolean remove(String code);

    List<PendingScenarioReservation> list();
}
