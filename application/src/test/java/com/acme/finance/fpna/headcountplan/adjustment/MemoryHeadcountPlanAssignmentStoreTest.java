package com.acme.finance.fpna.headcountplan.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanAssignmentStore store = HeadcountPlanAssignmentStores.newMemoryHeadcountPlanAssignmentStore();
        HeadcountPlanAssignment item = HeadcountPlanAssignments.newHeadcountPlanAssignment("code-683", "name-377");
        store.save(item);
        HeadcountPlanAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
