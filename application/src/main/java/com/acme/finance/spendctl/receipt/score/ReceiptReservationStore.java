package com.acme.finance.spendctl.receipt.score;

import java.util.List;
import java.util.Optional;

/** Keeps receipt reservations by code. */
public interface ReceiptReservationStore {
    Optional<ReceiptReservation> find(String code);

    void save(ReceiptReservation item);

    boolean remove(String code);

    List<ReceiptReservation> list();
}
