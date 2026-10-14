package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredCreditLineAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredCreditLineAssignmentStore store = TieredCreditLineAssignmentStores.newMemoryTieredCreditLineAssignmentStore();
        TieredCreditLineAssignment item = TieredCreditLineAssignments.newTieredCreditLineAssignment("code-944", "name-396");
        store.save(item);
        TieredCreditLineAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
