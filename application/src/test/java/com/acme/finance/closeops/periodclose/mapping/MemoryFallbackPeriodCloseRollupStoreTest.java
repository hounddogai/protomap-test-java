package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackPeriodCloseRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackPeriodCloseRollupStore store = FallbackPeriodCloseRollupStores.newMemoryFallbackPeriodCloseRollupStore();
        FallbackPeriodCloseRollup item = FallbackPeriodCloseRollups.newFallbackPeriodCloseRollup("code-870", "label-671");
        store.save(item);
        FallbackPeriodCloseRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
