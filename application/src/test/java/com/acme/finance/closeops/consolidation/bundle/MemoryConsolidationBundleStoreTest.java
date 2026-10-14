package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationBundleStore store = ConsolidationBundleStores.newMemoryConsolidationBundleStore();
        ConsolidationBundle item = ConsolidationBundles.newConsolidationBundle("code-842", "title-163");
        store.save(item);
        ConsolidationBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
