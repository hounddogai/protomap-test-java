package com.acme.finance.taxops.taxlot.plan;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled tax lot reservations by code. */
public interface ScheduledTaxLotReservationStore {
    Optional<ScheduledTaxLotReservation> find(String code);

    void save(ScheduledTaxLotReservation item);

    boolean remove(String code);

    List<ScheduledTaxLotReservation> list();
}
