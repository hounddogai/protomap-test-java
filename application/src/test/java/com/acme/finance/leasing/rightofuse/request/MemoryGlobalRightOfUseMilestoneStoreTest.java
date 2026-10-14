package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalRightOfUseMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalRightOfUseMilestoneStore store = GlobalRightOfUseMilestoneStores.newMemoryGlobalRightOfUseMilestoneStore();
        GlobalRightOfUseMilestone item = GlobalRightOfUseMilestones.newGlobalRightOfUseMilestone("code-980", "label-833");
        store.save(item);
        GlobalRightOfUseMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
