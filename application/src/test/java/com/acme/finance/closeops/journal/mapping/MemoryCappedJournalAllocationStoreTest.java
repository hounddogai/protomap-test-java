package com.acme.finance.closeops.journal.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedJournalAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedJournalAllocationStore store = CappedJournalAllocationStores.newMemoryCappedJournalAllocationStore();
        CappedJournalAllocation item = CappedJournalAllocations.newCappedJournalAllocation("code-47", "name-631");
        store.save(item);
        CappedJournalAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
