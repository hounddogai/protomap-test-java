package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualCashPositionBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualCashPositionBundleStore store = ManualCashPositionBundleStores.newMemoryManualCashPositionBundleStore();
        ManualCashPositionBundle item = ManualCashPositionBundles.newManualCashPositionBundle("code-859", "name-633");
        store.save(item);
        ManualCashPositionBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
