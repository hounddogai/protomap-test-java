package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalLeaseMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalLeaseMilestoneStore store = GlobalLeaseMilestoneStores.newMemoryGlobalLeaseMilestoneStore();
        GlobalLeaseMilestone item = GlobalLeaseMilestones.newGlobalLeaseMilestone("code-293", "label-682");
        store.save(item);
        GlobalLeaseMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
