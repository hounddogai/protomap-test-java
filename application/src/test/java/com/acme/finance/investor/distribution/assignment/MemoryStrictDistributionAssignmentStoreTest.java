package com.acme.finance.investor.distribution.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictDistributionAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictDistributionAssignmentStore store = StrictDistributionAssignmentStores.newMemoryStrictDistributionAssignmentStore();
        StrictDistributionAssignment item = StrictDistributionAssignments.newStrictDistributionAssignment("code-759", "name-318");
        store.save(item);
        StrictDistributionAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
