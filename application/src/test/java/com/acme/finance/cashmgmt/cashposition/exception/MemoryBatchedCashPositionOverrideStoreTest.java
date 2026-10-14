package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedCashPositionOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedCashPositionOverrideStore store = BatchedCashPositionOverrideStores.newMemoryBatchedCashPositionOverrideStore();
        BatchedCashPositionOverride item = BatchedCashPositionOverrides.newBatchedCashPositionOverride("code-483", "label-730");
        store.save(item);
        BatchedCashPositionOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
