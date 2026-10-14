package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientCollateralDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientCollateralDigestStore store = LenientCollateralDigestStores.newMemoryLenientCollateralDigestStore();
        LenientCollateralDigest item = LenientCollateralDigests.newLenientCollateralDigest("code-878", "label-741");
        store.save(item);
        LenientCollateralDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
