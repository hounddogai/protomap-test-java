package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultCreditLineAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultCreditLineAssignmentStore store = DefaultCreditLineAssignmentStores.newMemoryDefaultCreditLineAssignmentStore();
        DefaultCreditLineAssignment item = DefaultCreditLineAssignments.newDefaultCreditLineAssignment("code-875", "label-35");
        store.save(item);
        DefaultCreditLineAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
