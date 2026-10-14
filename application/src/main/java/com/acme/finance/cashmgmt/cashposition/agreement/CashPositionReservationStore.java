package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps cash position reservations by code. */
public interface CashPositionReservationStore {
    Optional<CashPositionReservation> find(String code);

    void save(CashPositionReservation item);

    boolean remove(String code);

    List<CashPositionReservation> list();
}
