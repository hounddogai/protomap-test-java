package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedCreditLineAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedCreditLineAssignmentStore store = WeightedCreditLineAssignmentStores.newMemoryWeightedCreditLineAssignmentStore();
        WeightedCreditLineAssignment item = WeightedCreditLineAssignments.newWeightedCreditLineAssignment("code-203", "title-28");
        store.save(item);
        WeightedCreditLineAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
