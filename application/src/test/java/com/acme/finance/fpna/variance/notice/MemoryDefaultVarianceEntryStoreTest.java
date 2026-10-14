package com.acme.finance.fpna.variance.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultVarianceEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultVarianceEntryStore store = DefaultVarianceEntryStores.newMemoryDefaultVarianceEntryStore();
        DefaultVarianceEntry item = DefaultVarianceEntries.newDefaultVarianceEntry("code-814", "title-780");
        store.save(item);
        DefaultVarianceEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
