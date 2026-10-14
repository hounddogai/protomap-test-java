package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalNexusRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalNexusRequestStore store = SeasonalNexusRequestStores.newMemorySeasonalNexusRequestStore();
        SeasonalNexusRequest item = SeasonalNexusRequests.newSeasonalNexusRequest("code-71", "title-417");
        store.save(item);
        SeasonalNexusRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
