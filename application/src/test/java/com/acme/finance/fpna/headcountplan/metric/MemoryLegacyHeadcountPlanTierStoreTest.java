package com.acme.finance.fpna.headcountplan.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyHeadcountPlanTierStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyHeadcountPlanTierStore store = LegacyHeadcountPlanTierStores.newMemoryLegacyHeadcountPlanTierStore();
        LegacyHeadcountPlanTier item = LegacyHeadcountPlanTiers.newLegacyHeadcountPlanTier("code-225", "name-86");
        store.save(item);
        LegacyHeadcountPlanTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
