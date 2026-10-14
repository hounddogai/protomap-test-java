package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryStatutoryReturnBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryStatutoryReturnBatchStore store = PrimaryStatutoryReturnBatchStores.newMemoryPrimaryStatutoryReturnBatchStore();
        PrimaryStatutoryReturnBatch item = PrimaryStatutoryReturnBatches.newPrimaryStatutoryReturnBatch("code-609", "name-522");
        store.save(item);
        PrimaryStatutoryReturnBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
