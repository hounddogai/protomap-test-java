package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepAssignmentStore store = SweepAssignmentStores.newMemorySweepAssignmentStore();
        SweepAssignment item = SweepAssignments.newSweepAssignment("code-462", "title-814");
        store.save(item);
        SweepAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
