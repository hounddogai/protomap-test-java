package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultHeadcountPlanAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultHeadcountPlanAssignmentStore store = DefaultHeadcountPlanAssignmentStores.newMemoryDefaultHeadcountPlanAssignmentStore();
        DefaultHeadcountPlanAssignment item = DefaultHeadcountPlanAssignments.newDefaultHeadcountPlanAssignment("code-548", "title-932");
        store.save(item);
        DefaultHeadcountPlanAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
