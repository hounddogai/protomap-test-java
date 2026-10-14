package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationAssignmentStore store = EliminationAssignmentStores.newMemoryEliminationAssignmentStore();
        EliminationAssignment item = EliminationAssignments.newEliminationAssignment("code-870", "title-472");
        store.save(item);
        EliminationAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
