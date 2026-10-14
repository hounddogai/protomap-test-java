package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredTaxLotTierStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredTaxLotTierStore store = TieredTaxLotTierStores.newMemoryTieredTaxLotTierStore();
        TieredTaxLotTier item = TieredTaxLotTiers.newTieredTaxLotTier("code-678", "title-588");
        store.save(item);
        TieredTaxLotTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
