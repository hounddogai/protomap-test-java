package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalNexusAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalNexusAdjustmentStore store = GlobalNexusAdjustmentStores.newMemoryGlobalNexusAdjustmentStore();
        GlobalNexusAdjustment item = GlobalNexusAdjustments.newGlobalNexusAdjustment("code-332", "name-669");
        store.save(item);
        GlobalNexusAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
