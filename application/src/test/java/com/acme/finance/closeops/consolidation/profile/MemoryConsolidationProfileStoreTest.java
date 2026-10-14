package com.acme.finance.closeops.consolidation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationProfileStore store = ConsolidationProfileStores.newMemoryConsolidationProfileStore();
        ConsolidationProfile item = ConsolidationProfiles.newConsolidationProfile("code-84", "label-476");
        store.save(item);
        ConsolidationProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
