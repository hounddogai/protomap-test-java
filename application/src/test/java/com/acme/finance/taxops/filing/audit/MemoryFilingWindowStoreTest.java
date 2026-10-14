package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingWindowStore store = FilingWindowStores.newMemoryFilingWindowStore();
        FilingWindow item = FilingWindows.newFilingWindow("code-405", "label-24");
        store.save(item);
        FilingWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
