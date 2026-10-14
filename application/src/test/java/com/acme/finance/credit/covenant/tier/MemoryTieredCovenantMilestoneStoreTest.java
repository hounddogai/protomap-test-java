package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredCovenantMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredCovenantMilestoneStore store = TieredCovenantMilestoneStores.newMemoryTieredCovenantMilestoneStore();
        TieredCovenantMilestone item = TieredCovenantMilestones.newTieredCovenantMilestone("code-905", "name-455");
        store.save(item);
        TieredCovenantMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
