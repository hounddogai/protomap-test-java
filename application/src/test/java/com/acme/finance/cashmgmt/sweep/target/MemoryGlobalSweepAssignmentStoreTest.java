package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalSweepAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalSweepAssignmentStore store = GlobalSweepAssignmentStores.newMemoryGlobalSweepAssignmentStore();
        GlobalSweepAssignment item = GlobalSweepAssignments.newGlobalSweepAssignment("code-203", "title-732");
        store.save(item);
        GlobalSweepAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
