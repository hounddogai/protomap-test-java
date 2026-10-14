package com.acme.finance.investor.fund.fundreservation;

import java.util.List;
import java.util.Optional;

/** Keeps regional fund reservations by code. */
public interface RegionalFundReservationStore {
    Optional<RegionalFundReservation> find(String code);

    void save(RegionalFundReservation item);

    boolean remove(String code);

    List<RegionalFundReservation> list();
}
