package com.acme.finance.taxops.withholding.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps withholding reservations by code. */
public interface WithholdingReservationStore {
    Optional<WithholdingReservation> find(String code);

    void save(WithholdingReservation item);

    boolean remove(String code);

    List<WithholdingReservation> list();
}
