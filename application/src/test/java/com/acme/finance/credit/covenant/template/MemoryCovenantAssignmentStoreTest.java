package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantAssignmentStore store = CovenantAssignmentStores.newMemoryCovenantAssignmentStore();
        CovenantAssignment item = CovenantAssignments.newCovenantAssignment("code-538", "label-636");
        store.save(item);
        CovenantAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
