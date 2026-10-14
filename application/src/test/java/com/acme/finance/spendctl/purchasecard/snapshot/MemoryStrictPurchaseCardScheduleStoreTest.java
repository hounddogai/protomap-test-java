package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictPurchaseCardScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictPurchaseCardScheduleStore store = StrictPurchaseCardScheduleStores.newMemoryStrictPurchaseCardScheduleStore();
        StrictPurchaseCardSchedule item = StrictPurchaseCardSchedules.newStrictPurchaseCardSchedule("code-803", "title-635");
        store.save(item);
        StrictPurchaseCardSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
