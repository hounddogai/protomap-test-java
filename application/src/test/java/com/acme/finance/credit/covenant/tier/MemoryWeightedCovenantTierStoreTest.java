package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedCovenantTierStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedCovenantTierStore store = WeightedCovenantTierStores.newMemoryWeightedCovenantTierStore();
        WeightedCovenantTier item = WeightedCovenantTiers.newWeightedCovenantTier("code-30", "label-357");
        store.save(item);
        WeightedCovenantTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
