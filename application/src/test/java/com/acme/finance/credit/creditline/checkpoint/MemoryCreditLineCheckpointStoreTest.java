package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineCheckpointStore store = CreditLineCheckpointStores.newMemoryCreditLineCheckpointStore();
        CreditLineCheckpoint item = CreditLineCheckpoints.newCreditLineCheckpoint("code-233", "title-753");
        store.save(item);
        CreditLineCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
