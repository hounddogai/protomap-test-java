package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredAccrualSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredAccrualSegmentStore store = TieredAccrualSegmentStores.newMemoryTieredAccrualSegmentStore();
        TieredAccrualSegment item = TieredAccrualSegments.newTieredAccrualSegment("code-658", "title-18");
        store.save(item);
        TieredAccrualSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
