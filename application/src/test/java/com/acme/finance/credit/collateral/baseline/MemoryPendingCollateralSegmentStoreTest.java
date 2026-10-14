package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingCollateralSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingCollateralSegmentStore store = PendingCollateralSegmentStores.newMemoryPendingCollateralSegmentStore();
        PendingCollateralSegment item = PendingCollateralSegments.newPendingCollateralSegment("code-381", "name-985");
        store.save(item);
        PendingCollateralSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
