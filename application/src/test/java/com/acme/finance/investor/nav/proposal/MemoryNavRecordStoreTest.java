package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        NavRecordStore store = NavRecordStores.newMemoryNavRecordStore();
        NavRecord item = NavRecords.newNavRecord("code-309", "label-559");
        store.save(item);
        NavRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
