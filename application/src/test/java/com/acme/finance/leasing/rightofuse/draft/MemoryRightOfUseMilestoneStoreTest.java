package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseMilestoneStore store = RightOfUseMilestoneStores.newMemoryRightOfUseMilestoneStore();
        RightOfUseMilestone item = RightOfUseMilestones.newRightOfUseMilestone("code-706", "title-480");
        store.save(item);
        RightOfUseMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
