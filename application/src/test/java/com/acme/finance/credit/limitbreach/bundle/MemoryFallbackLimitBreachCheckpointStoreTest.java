package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackLimitBreachCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackLimitBreachCheckpointStore store = FallbackLimitBreachCheckpointStores.newMemoryFallbackLimitBreachCheckpointStore();
        FallbackLimitBreachCheckpoint item = FallbackLimitBreachCheckpoints.newFallbackLimitBreachCheckpoint("code-774", "name-52");
        store.save(item);
        FallbackLimitBreachCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
