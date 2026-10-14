package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyCreditLineAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyCreditLineAssignmentStore store = LegacyCreditLineAssignmentStores.newMemoryLegacyCreditLineAssignmentStore();
        LegacyCreditLineAssignment item = LegacyCreditLineAssignments.newLegacyCreditLineAssignment("code-907", "name-436");
        store.save(item);
        LegacyCreditLineAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
