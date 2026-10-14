package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        NavEntryStore store = NavEntryStores.newMemoryNavEntryStore();
        NavEntry item = NavEntries.newNavEntry("code-472", "title-540");
        store.save(item);
        NavEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
