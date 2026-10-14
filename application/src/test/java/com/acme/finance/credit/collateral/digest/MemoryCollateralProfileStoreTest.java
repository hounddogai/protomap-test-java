package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralProfileStore store = CollateralProfileStores.newMemoryCollateralProfileStore();
        CollateralProfile item = CollateralProfiles.newCollateralProfile("code-947", "label-739");
        store.save(item);
        CollateralProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
