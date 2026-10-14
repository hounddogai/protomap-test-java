package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineAssignmentStore store = CreditLineAssignmentStores.newMemoryCreditLineAssignmentStore();
        CreditLineAssignment item = CreditLineAssignments.newCreditLineAssignment("code-379", "title-611");
        store.save(item);
        CreditLineAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
