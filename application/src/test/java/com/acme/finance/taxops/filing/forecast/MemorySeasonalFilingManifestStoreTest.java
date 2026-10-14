package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalFilingManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalFilingManifestStore store = SeasonalFilingManifestStores.newMemorySeasonalFilingManifestStore();
        SeasonalFilingManifest item = SeasonalFilingManifests.newSeasonalFilingManifest("code-437", "title-697");
        store.save(item);
        SeasonalFilingManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
