package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationSegmentStore store = ReconciliationSegmentStores.newMemoryReconciliationSegmentStore();
        ReconciliationSegment item = ReconciliationSegments.newReconciliationSegment("code-616", "title-222");
        store.save(item);
        ReconciliationSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
