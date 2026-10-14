package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredFundTierStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredFundTierStore store = TieredFundTierStores.newMemoryTieredFundTierStore();
        TieredFundTier item = TieredFundTiers.newTieredFundTier("code-385", "label-303");
        store.save(item);
        TieredFundTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
