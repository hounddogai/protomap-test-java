package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingCashPositionBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingCashPositionBundleStore store = PendingCashPositionBundleStores.newMemoryPendingCashPositionBundleStore();
        PendingCashPositionBundle item = PendingCashPositionBundles.newPendingCashPositionBundle("code-661", "title-786");
        store.save(item);
        PendingCashPositionBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
