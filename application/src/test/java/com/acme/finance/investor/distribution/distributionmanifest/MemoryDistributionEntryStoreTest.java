package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionEntryStore store = DistributionEntryStores.newMemoryDistributionEntryStore();
        DistributionEntry item = DistributionEntries.newDistributionEntry("code-200", "title-964");
        store.save(item);
        DistributionEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
