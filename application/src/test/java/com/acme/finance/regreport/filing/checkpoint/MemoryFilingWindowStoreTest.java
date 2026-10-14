package com.acme.finance.regreport.filing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingWindowStore store = FilingWindowStores.newMemoryFilingWindowStore();
        FilingWindow item = FilingWindows.newFilingWindow("code-698", "name-620");
        store.save(item);
        FilingWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
