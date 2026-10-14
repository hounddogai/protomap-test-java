package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionReservationStore store = CashPositionReservationStores.newMemoryCashPositionReservationStore();
        CashPositionReservation item = CashPositionReservations.newCashPositionReservation("code-600", "title-168");
        store.save(item);
        CashPositionReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
