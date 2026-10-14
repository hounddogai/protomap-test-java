package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalJournalGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalJournalGroupStore store = RegionalJournalGroupStores.newMemoryRegionalJournalGroupStore();
        RegionalJournalGroup item = RegionalJournalGroups.newRegionalJournalGroup("code-806", "label-438");
        store.save(item);
        RegionalJournalGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
