package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceOverrideStore store = StandalonePriceOverrideStores.newMemoryStandalonePriceOverrideStore();
        StandalonePriceOverride item = StandalonePriceOverrides.newStandalonePriceOverride("code-503", "title-809");
        store.save(item);
        StandalonePriceOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
