package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualPurchaseCardSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualPurchaseCardSlotStore store = ManualPurchaseCardSlotStores.newMemoryManualPurchaseCardSlotStore();
        ManualPurchaseCardSlot item = ManualPurchaseCardSlots.newManualPurchaseCardSlot("code-36", "label-773");
        store.save(item);
        ManualPurchaseCardSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
