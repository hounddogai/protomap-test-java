package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralDigestStore store = CollateralDigestStores.newMemoryCollateralDigestStore();
        CollateralDigest item = CollateralDigests.newCollateralDigest("code-401", "title-965");
        store.save(item);
        CollateralDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
