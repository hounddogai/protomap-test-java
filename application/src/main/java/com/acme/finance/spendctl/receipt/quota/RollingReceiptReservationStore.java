package com.acme.finance.spendctl.receipt.quota;

import java.util.List;
import java.util.Optional;

/** Keeps rolling receipt reservations by code. */
public interface RollingReceiptReservationStore {
    Optional<RollingReceiptReservation> find(String code);

    void save(RollingReceiptReservation item);

    boolean remove(String code);

    List<RollingReceiptReservation> list();
}
