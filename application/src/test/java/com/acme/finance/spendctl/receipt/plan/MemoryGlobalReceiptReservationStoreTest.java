package com.acme.finance.spendctl.receipt.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalReceiptReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalReceiptReservationStore store = GlobalReceiptReservationStores.newMemoryGlobalReceiptReservationStore();
        GlobalReceiptReservation item = GlobalReceiptReservations.newGlobalReceiptReservation("code-496", "label-73");
        store.save(item);
        GlobalReceiptReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
