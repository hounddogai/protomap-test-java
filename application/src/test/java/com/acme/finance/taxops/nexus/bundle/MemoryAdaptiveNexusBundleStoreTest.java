package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveNexusBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveNexusBundleStore store = AdaptiveNexusBundleStores.newMemoryAdaptiveNexusBundleStore();
        AdaptiveNexusBundle item = AdaptiveNexusBundles.newAdaptiveNexusBundle("code-234", "label-738");
        store.save(item);
        AdaptiveNexusBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
