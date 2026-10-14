package com.acme.finance.fpna.headcountplan.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualHeadcountPlanAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualHeadcountPlanAssignmentStore store = ManualHeadcountPlanAssignmentStores.newMemoryManualHeadcountPlanAssignmentStore();
        ManualHeadcountPlanAssignment item = ManualHeadcountPlanAssignments.newManualHeadcountPlanAssignment("code-273", "label-772");
        store.save(item);
        ManualHeadcountPlanAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
