package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedAllocationEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedAllocationEntryStore store = BatchedAllocationEntryStores.newMemoryBatchedAllocationEntryStore();
        BatchedAllocationEntry item = BatchedAllocationEntries.newBatchedAllocationEntry("code-937", "title-173");
        store.save(item);
        BatchedAllocationEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
