package com.acme.finance.closeops.consolidation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation reservations by code. */
public interface ConsolidationReservationStore {
    Optional<ConsolidationReservation> find(String code);

    void save(ConsolidationReservation item);

    boolean remove(String code);

    List<ConsolidationReservation> list();
}
