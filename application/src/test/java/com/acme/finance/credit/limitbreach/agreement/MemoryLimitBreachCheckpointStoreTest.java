package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachCheckpointStore store = LimitBreachCheckpointStores.newMemoryLimitBreachCheckpointStore();
        LimitBreachCheckpoint item = LimitBreachCheckpoints.newLimitBreachCheckpoint("code-408", "title-887");
        store.save(item);
        LimitBreachCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
