package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalFilingTierStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalFilingTierStore store = SeasonalFilingTierStores.newMemorySeasonalFilingTierStore();
        SeasonalFilingTier item = SeasonalFilingTiers.newSeasonalFilingTier("code-882", "label-394");
        store.save(item);
        SeasonalFilingTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
