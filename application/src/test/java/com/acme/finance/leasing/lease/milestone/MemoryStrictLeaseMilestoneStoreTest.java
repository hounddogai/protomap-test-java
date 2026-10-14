package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictLeaseMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictLeaseMilestoneStore store = StrictLeaseMilestoneStores.newMemoryStrictLeaseMilestoneStore();
        StrictLeaseMilestone item = StrictLeaseMilestones.newStrictLeaseMilestone("code-984", "title-20");
        store.save(item);
        StrictLeaseMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
