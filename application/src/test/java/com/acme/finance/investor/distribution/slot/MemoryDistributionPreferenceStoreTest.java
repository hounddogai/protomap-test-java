package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionPreferenceStore store = DistributionPreferenceStores.newMemoryDistributionPreferenceStore();
        DistributionPreference item = DistributionPreferences.newDistributionPreference("code-983", "label-175");
        store.save(item);
        DistributionPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
