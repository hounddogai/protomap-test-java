package com.acme.finance.spendctl.policybreach.metric;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach reservations by code. */
public interface PolicyBreachReservationStore {
    Optional<PolicyBreachReservation> find(String code);

    void save(PolicyBreachReservation item);

    boolean remove(String code);

    List<PolicyBreachReservation> list();
}
