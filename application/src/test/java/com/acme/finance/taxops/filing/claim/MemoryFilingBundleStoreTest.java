package com.acme.finance.taxops.filing.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingBundleStore store = FilingBundleStores.newMemoryFilingBundleStore();
        FilingBundle item = FilingBundles.newFilingBundle("code-80", "label-373");
        store.save(item);
        FilingBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
