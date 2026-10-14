package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalAccrualAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalAccrualAssignmentStore store = GlobalAccrualAssignmentStores.newMemoryGlobalAccrualAssignmentStore();
        GlobalAccrualAssignment item = GlobalAccrualAssignments.newGlobalAccrualAssignment("code-18", "title-737");
        store.save(item);
        GlobalAccrualAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
