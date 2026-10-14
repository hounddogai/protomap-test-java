package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralSegmentStore store = CollateralSegmentStores.newMemoryCollateralSegmentStore();
        CollateralSegment item = CollateralSegments.newCollateralSegment("code-98", "title-6");
        store.save(item);
        CollateralSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
