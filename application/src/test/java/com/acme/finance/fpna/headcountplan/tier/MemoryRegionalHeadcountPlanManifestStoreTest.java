package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalHeadcountPlanManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalHeadcountPlanManifestStore store = RegionalHeadcountPlanManifestStores.newMemoryRegionalHeadcountPlanManifestStore();
        RegionalHeadcountPlanManifest item = RegionalHeadcountPlanManifests.newRegionalHeadcountPlanManifest("code-677", "title-743");
        store.save(item);
        RegionalHeadcountPlanManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
