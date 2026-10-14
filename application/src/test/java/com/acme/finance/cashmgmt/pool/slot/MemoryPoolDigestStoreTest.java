package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolDigestStore store = PoolDigestStores.newMemoryPoolDigestStore();
        PoolDigest item = PoolDigests.newPoolDigest("code-445", "name-460");
        store.save(item);
        PoolDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
