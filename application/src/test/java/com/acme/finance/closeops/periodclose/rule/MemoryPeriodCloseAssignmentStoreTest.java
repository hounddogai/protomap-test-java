package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseAssignmentStore store = PeriodCloseAssignmentStores.newMemoryPeriodCloseAssignmentStore();
        PeriodCloseAssignment item = PeriodCloseAssignments.newPeriodCloseAssignment("code-655", "label-64");
        store.save(item);
        PeriodCloseAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
