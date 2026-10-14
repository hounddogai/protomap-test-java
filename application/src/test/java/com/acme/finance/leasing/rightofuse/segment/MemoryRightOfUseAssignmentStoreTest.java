package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseAssignmentStore store = RightOfUseAssignmentStores.newMemoryRightOfUseAssignmentStore();
        RightOfUseAssignment item = RightOfUseAssignments.newRightOfUseAssignment("code-409", "name-393");
        store.save(item);
        RightOfUseAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
