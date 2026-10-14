package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps capped spend limit reservations by code. */
public interface CappedSpendLimitReservationStore {
    Optional<CappedSpendLimitReservation> find(String code);

    void save(CappedSpendLimitReservation item);

    boolean remove(String code);

    List<CappedSpendLimitReservation> list();
}
