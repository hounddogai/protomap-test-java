package com.acme.finance.investor.nav.navoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalNavMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalNavMappingStore store = SeasonalNavMappingStores.newMemorySeasonalNavMappingStore();
        SeasonalNavMapping item = SeasonalNavMappings.newSeasonalNavMapping("code-486", "title-159");
        store.save(item);
        SeasonalNavMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
