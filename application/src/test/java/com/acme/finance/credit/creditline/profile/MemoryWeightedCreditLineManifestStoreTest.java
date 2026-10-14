package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedCreditLineManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedCreditLineManifestStore store = WeightedCreditLineManifestStores.newMemoryWeightedCreditLineManifestStore();
        WeightedCreditLineManifest item = WeightedCreditLineManifests.newWeightedCreditLineManifest("code-583", "title-559");
        store.save(item);
        WeightedCreditLineManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
