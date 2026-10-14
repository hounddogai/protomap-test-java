package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyRightOfUseAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyRightOfUseAssignmentStore store = LegacyRightOfUseAssignmentStores.newMemoryLegacyRightOfUseAssignmentStore();
        LegacyRightOfUseAssignment item = LegacyRightOfUseAssignments.newLegacyRightOfUseAssignment("code-411", "name-392");
        store.save(item);
        LegacyRightOfUseAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
