package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralRequestStore store = CollateralRequestStores.newMemoryCollateralRequestStore();
        CollateralRequest item = CollateralRequests.newCollateralRequest("code-211", "name-907");
        store.save(item);
        CollateralRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
