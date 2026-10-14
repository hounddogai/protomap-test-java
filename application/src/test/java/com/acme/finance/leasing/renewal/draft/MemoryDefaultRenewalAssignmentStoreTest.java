package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultRenewalAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultRenewalAssignmentStore store = DefaultRenewalAssignmentStores.newMemoryDefaultRenewalAssignmentStore();
        DefaultRenewalAssignment item = DefaultRenewalAssignments.newDefaultRenewalAssignment("code-654", "title-564");
        store.save(item);
        DefaultRenewalAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
