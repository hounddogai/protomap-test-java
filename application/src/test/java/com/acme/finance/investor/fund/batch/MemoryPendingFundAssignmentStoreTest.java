package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingFundAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingFundAssignmentStore store = PendingFundAssignmentStores.newMemoryPendingFundAssignmentStore();
        PendingFundAssignment item = PendingFundAssignments.newPendingFundAssignment("code-16", "label-391");
        store.save(item);
        PendingFundAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
