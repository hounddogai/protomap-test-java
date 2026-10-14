package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanMilestoneStore store = HeadcountPlanMilestoneStores.newMemoryHeadcountPlanMilestoneStore();
        HeadcountPlanMilestone item = HeadcountPlanMilestones.newHeadcountPlanMilestone("code-572", "title-275");
        store.save(item);
        HeadcountPlanMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
