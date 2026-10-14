package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedCollateralManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedCollateralManifestStore store = CappedCollateralManifestStores.newMemoryCappedCollateralManifestStore();
        CappedCollateralManifest item = CappedCollateralManifests.newCappedCollateralManifest("code-26", "label-386");
        store.save(item);
        CappedCollateralManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
