package com.acme.finance.investor.fund.summary;

import java.util.List;
import java.util.Optional;

/** Keeps fund reservations by code. */
public interface FundReservationStore {
    Optional<FundReservation> find(String code);

    void save(FundReservation item);

    boolean remove(String code);

    List<FundReservation> list();
}
