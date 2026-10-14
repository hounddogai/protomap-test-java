package com.acme.finance.spendctl.receipt.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps legacy receipt reservations by code. */
public interface LegacyReceiptReservationStore {
    Optional<LegacyReceiptReservation> find(String code);

    void save(LegacyReceiptReservation item);

    boolean remove(String code);

    List<LegacyReceiptReservation> list();
}
