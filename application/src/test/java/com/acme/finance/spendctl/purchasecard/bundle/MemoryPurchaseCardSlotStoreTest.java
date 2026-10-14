package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardSlotStore store = PurchaseCardSlotStores.newMemoryPurchaseCardSlotStore();
        PurchaseCardSlot item = PurchaseCardSlots.newPurchaseCardSlot("code-579", "title-616");
        store.save(item);
        PurchaseCardSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
