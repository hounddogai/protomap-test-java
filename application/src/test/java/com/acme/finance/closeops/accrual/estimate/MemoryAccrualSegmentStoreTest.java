package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualSegmentStore store = AccrualSegmentStores.newMemoryAccrualSegmentStore();
        AccrualSegment item = AccrualSegments.newAccrualSegment("code-964", "name-55");
        store.save(item);
        AccrualSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
