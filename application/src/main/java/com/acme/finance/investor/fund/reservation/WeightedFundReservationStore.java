package com.acme.finance.investor.fund.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps weighted fund reservations by code. */
public interface WeightedFundReservationStore {
    Optional<WeightedFundReservation> find(String code);

    void save(WeightedFundReservation item);

    boolean remove(String code);

    List<WeightedFundReservation> list();
}
