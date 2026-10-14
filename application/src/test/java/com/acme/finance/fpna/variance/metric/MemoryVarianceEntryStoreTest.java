package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceEntryStore store = VarianceEntryStores.newMemoryVarianceEntryStore();
        VarianceEntry item = VarianceEntries.newVarianceEntry("code-768", "name-957");
        store.save(item);
        VarianceEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
