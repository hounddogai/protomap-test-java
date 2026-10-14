package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedTaxReturnCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedTaxReturnCheckpointStore store = CappedTaxReturnCheckpointStores.newMemoryCappedTaxReturnCheckpointStore();
        CappedTaxReturnCheckpoint item = CappedTaxReturnCheckpoints.newCappedTaxReturnCheckpoint("code-600", "name-664");
        store.save(item);
        CappedTaxReturnCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
