package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingRecordStore store = FilingRecordStores.newMemoryFilingRecordStore();
        FilingRecord item = FilingRecords.newFilingRecord("code-844", "label-739");
        store.save(item);
        FilingRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
