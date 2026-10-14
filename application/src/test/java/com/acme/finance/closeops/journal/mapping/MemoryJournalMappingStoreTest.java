package com.acme.finance.closeops.journal.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalMappingStore store = JournalMappingStores.newMemoryJournalMappingStore();
        JournalMapping item = JournalMappings.newJournalMapping("code-491", "title-277");
        store.save(item);
        JournalMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
