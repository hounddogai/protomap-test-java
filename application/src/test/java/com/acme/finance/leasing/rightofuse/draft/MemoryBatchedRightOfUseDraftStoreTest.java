package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedRightOfUseDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedRightOfUseDraftStore store = BatchedRightOfUseDraftStores.newMemoryBatchedRightOfUseDraftStore();
        BatchedRightOfUseDraft item = BatchedRightOfUseDrafts.newBatchedRightOfUseDraft("code-335", "title-913");
        store.save(item);
        BatchedRightOfUseDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
