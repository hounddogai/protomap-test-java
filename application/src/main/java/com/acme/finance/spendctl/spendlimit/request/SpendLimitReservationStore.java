package com.acme.finance.spendctl.spendlimit.request;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit reservations by code. */
public interface SpendLimitReservationStore {
    Optional<SpendLimitReservation> find(String code);

    void save(SpendLimitReservation item);

    boolean remove(String code);

    List<SpendLimitReservation> list();
}
