package com.acme.finance.taxops.filing.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingEntryStore store = FilingEntryStores.newMemoryFilingEntryStore();
        FilingEntry item = FilingEntries.newFilingEntry("code-375", "title-482");
        store.save(item);
        FilingEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
