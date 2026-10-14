package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingWindowStore store = WithholdingWindowStores.newMemoryWithholdingWindowStore();
        WithholdingWindow item = WithholdingWindows.newWithholdingWindow("code-641", "title-533");
        store.save(item);
        WithholdingWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
