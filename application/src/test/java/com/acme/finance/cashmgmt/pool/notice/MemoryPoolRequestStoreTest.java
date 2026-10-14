package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolRequestStore store = PoolRequestStores.newMemoryPoolRequestStore();
        PoolRequest item = PoolRequests.newPoolRequest("code-661", "label-181");
        store.save(item);
        PoolRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
