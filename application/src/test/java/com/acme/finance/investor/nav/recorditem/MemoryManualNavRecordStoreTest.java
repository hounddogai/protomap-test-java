package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualNavRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualNavRecordStore store = ManualNavRecordStores.newMemoryManualNavRecordStore();
        ManualNavRecord item = ManualNavRecords.newManualNavRecord("code-712", "name-572");
        store.save(item);
        ManualNavRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
