package com.acme.finance.revrec.standaloneprice.pricemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientStandalonePriceManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientStandalonePriceManifestStore store = LenientStandalonePriceManifestStores.newMemoryLenientStandalonePriceManifestStore();
        LenientStandalonePriceManifest item = LenientStandalonePriceManifests.newLenientStandalonePriceManifest("code-2", "label-161");
        store.save(item);
        LenientStandalonePriceManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
