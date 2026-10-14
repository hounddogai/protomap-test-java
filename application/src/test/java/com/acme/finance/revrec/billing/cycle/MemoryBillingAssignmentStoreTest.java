package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingAssignmentStore store = BillingAssignmentStores.newMemoryBillingAssignmentStore();
        BillingAssignment item = BillingAssignments.newBillingAssignment("code-737", "title-670");
        store.save(item);
        BillingAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
