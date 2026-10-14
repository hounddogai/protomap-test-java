package com.acme.finance.revrec.standaloneprice.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedStandalonePriceClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedStandalonePriceClaimStore store = CappedStandalonePriceClaimStores.newMemoryCappedStandalonePriceClaimStore();
        CappedStandalonePriceClaim item = CappedStandalonePriceClaims.newCappedStandalonePriceClaim("code-628", "name-724");
        store.save(item);
        CappedStandalonePriceClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
