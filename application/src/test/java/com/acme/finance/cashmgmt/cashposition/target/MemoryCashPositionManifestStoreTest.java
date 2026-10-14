package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionManifestStore store = CashPositionManifestStores.newMemoryCashPositionManifestStore();
        CashPositionManifest item = CashPositionManifests.newCashPositionManifest("code-230", "name-197");
        store.save(item);
        CashPositionManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
