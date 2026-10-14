package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingReceiptReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingReceiptReservationStore store = RollingReceiptReservationStores.newMemoryRollingReceiptReservationStore();
        RollingReceiptReservation item = RollingReceiptReservations.newRollingReceiptReservation("code-864", "title-245");
        store.save(item);
        RollingReceiptReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
