package com.acme.finance.cashmgmt.cashposition.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionBaselineStore store = CashPositionBaselineStores.newMemoryCashPositionBaselineStore();
        CashPositionBaseline item = CashPositionBaselines.newCashPositionBaseline("code-912", "name-954");
        store.save(item);
        CashPositionBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
