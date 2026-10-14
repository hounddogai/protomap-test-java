package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionBundleStore store = CashPositionBundleStores.newMemoryCashPositionBundleStore();
        CashPositionBundle item = CashPositionBundles.newCashPositionBundle("code-517", "name-219");
        store.save(item);
        CashPositionBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
