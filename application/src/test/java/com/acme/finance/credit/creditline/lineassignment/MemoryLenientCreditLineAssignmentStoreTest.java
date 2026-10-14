package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientCreditLineAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientCreditLineAssignmentStore store = LenientCreditLineAssignmentStores.newMemoryLenientCreditLineAssignmentStore();
        LenientCreditLineAssignment item = LenientCreditLineAssignments.newLenientCreditLineAssignment("code-374", "title-164");
        store.save(item);
        LenientCreditLineAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
