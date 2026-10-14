package com.acme.finance.regreport.statutoryreturn.request;

import java.util.List;
import java.util.Optional;

/** Keeps legacy statutory return reservations by code. */
public interface LegacyStatutoryReturnReservationStore {
    Optional<LegacyStatutoryReturnReservation> find(String code);

    void save(LegacyStatutoryReturnReservation item);

    boolean remove(String code);

    List<LegacyStatutoryReturnReservation> list();
}
