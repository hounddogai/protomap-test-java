package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralEntryStore store = CollateralEntryStores.newMemoryCollateralEntryStore();
        CollateralEntry item = CollateralEntries.newCollateralEntry("code-221", "name-2");
        store.save(item);
        CollateralEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
