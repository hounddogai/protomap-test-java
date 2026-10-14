package com.acme.finance.taxops.taxlot.profile;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot reservations by code. */
public interface TaxLotReservationStore {
    Optional<TaxLotReservation> find(String code);

    void save(TaxLotReservation item);

    boolean remove(String code);

    List<TaxLotReservation> list();
}
