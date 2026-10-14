package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryAccrualAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryAccrualAssignmentStore store = PrimaryAccrualAssignmentStores.newMemoryPrimaryAccrualAssignmentStore();
        PrimaryAccrualAssignment item = PrimaryAccrualAssignments.newPrimaryAccrualAssignment("code-203", "title-570");
        store.save(item);
        PrimaryAccrualAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
