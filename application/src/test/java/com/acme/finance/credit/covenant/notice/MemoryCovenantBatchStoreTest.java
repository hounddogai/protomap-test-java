package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantBatchStore store = CovenantBatchStores.newMemoryCovenantBatchStore();
        CovenantBatch item = CovenantBatches.newCovenantBatch("code-483", "label-983");
        store.save(item);
        CovenantBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
