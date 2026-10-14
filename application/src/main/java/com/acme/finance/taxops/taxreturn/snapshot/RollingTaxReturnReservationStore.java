package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps rolling tax return reservations by code. */
public interface RollingTaxReturnReservationStore {
    Optional<RollingTaxReturnReservation> find(String code);

    void save(RollingTaxReturnReservation item);

    boolean remove(String code);

    List<RollingTaxReturnReservation> list();
}
