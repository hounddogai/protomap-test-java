package com.acme.finance.spendctl.receipt.plan;

import java.util.List;
import java.util.Optional;

/** Keeps global receipt reservations by code. */
public interface GlobalReceiptReservationStore {
    Optional<GlobalReceiptReservation> find(String code);

    void save(GlobalReceiptReservation item);

    boolean remove(String code);

    List<GlobalReceiptReservation> list();
}
