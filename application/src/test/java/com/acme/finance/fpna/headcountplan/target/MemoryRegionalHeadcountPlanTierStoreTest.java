package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalHeadcountPlanTierStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalHeadcountPlanTierStore store = RegionalHeadcountPlanTierStores.newMemoryRegionalHeadcountPlanTierStore();
        RegionalHeadcountPlanTier item = RegionalHeadcountPlanTiers.newRegionalHeadcountPlanTier("code-376", "name-345");
        store.save(item);
        RegionalHeadcountPlanTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
