package com.acme.finance.cashmgmt.pool.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolMilestoneStore store = PoolMilestoneStores.newMemoryPoolMilestoneStore();
        PoolMilestone item = PoolMilestones.newPoolMilestone("code-159", "name-757");
        store.save(item);
        PoolMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
