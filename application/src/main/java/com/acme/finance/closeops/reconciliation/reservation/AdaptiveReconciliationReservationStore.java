package com.acme.finance.closeops.reconciliation.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive reconciliation reservations by code. */
public interface AdaptiveReconciliationReservationStore {
    Optional<AdaptiveReconciliationReservation> find(String code);

    void save(AdaptiveReconciliationReservation item);

    boolean remove(String code);

    List<AdaptiveReconciliationReservation> list();
}
