package com.acme.finance.revrec.deferral.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps deferral reservations by code. */
public interface DeferralReservationStore {
    Optional<DeferralReservation> find(String code);

    void save(DeferralReservation item);

    boolean remove(String code);

    List<DeferralReservation> list();
}
