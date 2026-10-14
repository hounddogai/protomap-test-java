package com.acme.finance.fpna.driver.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalDriverMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalDriverMilestoneStore store = GlobalDriverMilestoneStores.newMemoryGlobalDriverMilestoneStore();
        GlobalDriverMilestone item = GlobalDriverMilestones.newGlobalDriverMilestone("code-58", "label-236");
        store.save(item);
        GlobalDriverMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
