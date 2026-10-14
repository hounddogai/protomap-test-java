package com.acme.finance.leasing.amortization.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps weighted amortization reservations by code. */
public interface WeightedAmortizationReservationStore {
    Optional<WeightedAmortizationReservation> find(String code);

    void save(WeightedAmortizationReservation item);

    boolean remove(String code);

    List<WeightedAmortizationReservation> list();
}
