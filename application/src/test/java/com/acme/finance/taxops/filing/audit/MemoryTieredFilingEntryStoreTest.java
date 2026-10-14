package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredFilingEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredFilingEntryStore store = TieredFilingEntryStores.newMemoryTieredFilingEntryStore();
        TieredFilingEntry item = TieredFilingEntries.newTieredFilingEntry("code-830", "title-706");
        store.save(item);
        TieredFilingEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
