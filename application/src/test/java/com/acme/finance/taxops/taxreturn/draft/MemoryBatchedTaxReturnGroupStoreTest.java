package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedTaxReturnGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedTaxReturnGroupStore store = BatchedTaxReturnGroupStores.newMemoryBatchedTaxReturnGroupStore();
        BatchedTaxReturnGroup item = BatchedTaxReturnGroups.newBatchedTaxReturnGroup("code-894", "label-244");
        store.save(item);
        BatchedTaxReturnGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
