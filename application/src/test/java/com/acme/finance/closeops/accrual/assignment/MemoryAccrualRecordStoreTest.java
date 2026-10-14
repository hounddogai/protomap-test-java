package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualRecordStore store = AccrualRecordStores.newMemoryAccrualRecordStore();
        AccrualRecord item = AccrualRecords.newAccrualRecord("code-174", "title-947");
        store.save(item);
        AccrualRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
