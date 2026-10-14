package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardScheduleStore store = PurchaseCardScheduleStores.newMemoryPurchaseCardScheduleStore();
        PurchaseCardSchedule item = PurchaseCardSchedules.newPurchaseCardSchedule("code-303", "title-17");
        store.save(item);
        PurchaseCardSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
