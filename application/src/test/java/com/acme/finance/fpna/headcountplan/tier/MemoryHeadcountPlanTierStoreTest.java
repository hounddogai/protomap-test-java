package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanTierStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanTierStore store = HeadcountPlanTierStores.newMemoryHeadcountPlanTierStore();
        HeadcountPlanTier item = HeadcountPlanTiers.newHeadcountPlanTier("code-569", "title-339");
        store.save(item);
        HeadcountPlanTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
