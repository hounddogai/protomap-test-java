package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolSnapshotStore store = PoolSnapshotStores.newMemoryPoolSnapshotStore();
        PoolSnapshot item = PoolSnapshots.newPoolSnapshot("code-401", "name-701");
        store.save(item);
        PoolSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
