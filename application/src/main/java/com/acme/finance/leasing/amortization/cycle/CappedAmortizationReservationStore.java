package com.acme.finance.leasing.amortization.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps capped amortization reservations by code. */
public interface CappedAmortizationReservationStore {
    Optional<CappedAmortizationReservation> find(String code);

    void save(CappedAmortizationReservation item);

    boolean remove(String code);

    List<CappedAmortizationReservation> list();
}
