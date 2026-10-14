package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation reservations by code. */
public interface PerformanceObligationReservationStore {
    Optional<PerformanceObligationReservation> find(String code);

    void save(PerformanceObligationReservation item);

    boolean remove(String code);

    List<PerformanceObligationReservation> list();
}
