package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionWindowStore store = DistributionWindowStores.newMemoryDistributionWindowStore();
        DistributionWindow item = DistributionWindows.newDistributionWindow("code-718", "title-639");
        store.save(item);
        DistributionWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
