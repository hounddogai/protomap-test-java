package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationDraftStore store = AllocationDraftStores.newMemoryAllocationDraftStore();
        AllocationDraft item = AllocationDrafts.newAllocationDraft("code-577", "label-466");
        store.save(item);
        AllocationDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
