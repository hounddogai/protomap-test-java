package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualRightOfUseAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualRightOfUseAssignmentStore store = ManualRightOfUseAssignmentStores.newMemoryManualRightOfUseAssignmentStore();
        ManualRightOfUseAssignment item = ManualRightOfUseAssignments.newManualRightOfUseAssignment("code-85", "title-68");
        store.save(item);
        ManualRightOfUseAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
