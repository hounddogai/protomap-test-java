package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionSegmentStore store = CashPositionSegmentStores.newMemoryCashPositionSegmentStore();
        CashPositionSegment item = CashPositionSegments.newCashPositionSegment("code-552", "title-762");
        store.save(item);
        CashPositionSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
