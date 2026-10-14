package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictFilingEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictFilingEntryStore store = StrictFilingEntryStores.newMemoryStrictFilingEntryStore();
        StrictFilingEntry item = StrictFilingEntries.newStrictFilingEntry("code-301", "title-577");
        store.save(item);
        StrictFilingEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
