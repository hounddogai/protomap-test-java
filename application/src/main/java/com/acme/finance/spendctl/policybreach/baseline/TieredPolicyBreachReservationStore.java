package com.acme.finance.spendctl.policybreach.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps tiered policy breach reservations by code. */
public interface TieredPolicyBreachReservationStore {
    Optional<TieredPolicyBreachReservation> find(String code);

    void save(TieredPolicyBreachReservation item);

    boolean remove(String code);

    List<TieredPolicyBreachReservation> list();
}
