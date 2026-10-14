package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepTierStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepTierStore store = SweepTierStores.newMemorySweepTierStore();
        SweepTier item = SweepTiers.newSweepTier("code-658", "label-445");
        store.save(item);
        SweepTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
