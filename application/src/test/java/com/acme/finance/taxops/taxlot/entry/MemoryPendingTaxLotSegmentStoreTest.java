package com.acme.finance.taxops.taxlot.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingTaxLotSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingTaxLotSegmentStore store = PendingTaxLotSegmentStores.newMemoryPendingTaxLotSegmentStore();
        PendingTaxLotSegment item = PendingTaxLotSegments.newPendingTaxLotSegment("code-152", "title-866");
        store.save(item);
        PendingTaxLotSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
