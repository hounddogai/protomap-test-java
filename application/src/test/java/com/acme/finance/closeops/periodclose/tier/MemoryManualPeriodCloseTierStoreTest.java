package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualPeriodCloseTierStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualPeriodCloseTierStore store = ManualPeriodCloseTierStores.newMemoryManualPeriodCloseTierStore();
        ManualPeriodCloseTier item = ManualPeriodCloseTiers.newManualPeriodCloseTier("code-678", "name-349");
        store.save(item);
        ManualPeriodCloseTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
