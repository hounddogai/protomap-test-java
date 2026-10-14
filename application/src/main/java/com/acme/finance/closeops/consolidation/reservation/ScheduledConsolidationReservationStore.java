package com.acme.finance.closeops.consolidation.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled consolidation reservations by code. */
public interface ScheduledConsolidationReservationStore {
    Optional<ScheduledConsolidationReservation> find(String code);

    void save(ScheduledConsolidationReservation item);

    boolean remove(String code);

    List<ScheduledConsolidationReservation> list();
}
