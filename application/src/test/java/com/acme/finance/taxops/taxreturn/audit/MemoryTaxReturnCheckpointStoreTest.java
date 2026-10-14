package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnCheckpointStore store = TaxReturnCheckpointStores.newMemoryTaxReturnCheckpointStore();
        TaxReturnCheckpoint item = TaxReturnCheckpoints.newTaxReturnCheckpoint("code-225", "name-398");
        store.save(item);
        TaxReturnCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
