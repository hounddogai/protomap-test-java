package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingRightOfUseMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingRightOfUseMilestoneStore store = RollingRightOfUseMilestoneStores.newMemoryRollingRightOfUseMilestoneStore();
        RollingRightOfUseMilestone item = RollingRightOfUseMilestones.newRollingRightOfUseMilestone("code-985", "label-481");
        store.save(item);
        RollingRightOfUseMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
