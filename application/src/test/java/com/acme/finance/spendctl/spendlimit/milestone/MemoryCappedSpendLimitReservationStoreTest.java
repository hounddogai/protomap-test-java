package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedSpendLimitReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedSpendLimitReservationStore store = CappedSpendLimitReservationStores.newMemoryCappedSpendLimitReservationStore();
        CappedSpendLimitReservation item = CappedSpendLimitReservations.newCappedSpendLimitReservation("code-288", "title-988");
        store.save(item);
        CappedSpendLimitReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
