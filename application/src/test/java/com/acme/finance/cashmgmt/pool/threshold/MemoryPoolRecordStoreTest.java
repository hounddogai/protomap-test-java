package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolRecordStore store = PoolRecordStores.newMemoryPoolRecordStore();
        PoolRecord item = PoolRecords.newPoolRecord("code-812", "name-171");
        store.save(item);
        PoolRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
