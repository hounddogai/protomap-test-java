package com.acme.finance.closeops.journal.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalJournalGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalJournalGroupStore store = GlobalJournalGroupStores.newMemoryGlobalJournalGroupStore();
        GlobalJournalGroup item = GlobalJournalGroups.newGlobalJournalGroup("code-437", "name-974");
        store.save(item);
        GlobalJournalGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
