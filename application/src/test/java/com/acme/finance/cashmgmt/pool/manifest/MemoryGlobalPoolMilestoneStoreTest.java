package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalPoolMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalPoolMilestoneStore store = GlobalPoolMilestoneStores.newMemoryGlobalPoolMilestoneStore();
        GlobalPoolMilestone item = GlobalPoolMilestones.newGlobalPoolMilestone("code-276", "label-139");
        store.save(item);
        GlobalPoolMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
