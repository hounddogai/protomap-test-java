package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualCovenantRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualCovenantRecordStore store = ManualCovenantRecordStores.newMemoryManualCovenantRecordStore();
        ManualCovenantRecord item = ManualCovenantRecords.newManualCovenantRecord("code-34", "title-601");
        store.save(item);
        ManualCovenantRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
