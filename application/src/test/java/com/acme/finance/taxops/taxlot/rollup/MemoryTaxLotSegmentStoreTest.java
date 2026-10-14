package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotSegmentStore store = TaxLotSegmentStores.newMemoryTaxLotSegmentStore();
        TaxLotSegment item = TaxLotSegments.newTaxLotSegment("code-114", "label-793");
        store.save(item);
        TaxLotSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
