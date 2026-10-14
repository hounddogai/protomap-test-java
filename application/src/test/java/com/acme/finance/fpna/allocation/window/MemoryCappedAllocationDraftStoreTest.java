package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedAllocationDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedAllocationDraftStore store = CappedAllocationDraftStores.newMemoryCappedAllocationDraftStore();
        CappedAllocationDraft item = CappedAllocationDrafts.newCappedAllocationDraft("code-23", "title-965");
        store.save(item);
        CappedAllocationDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
