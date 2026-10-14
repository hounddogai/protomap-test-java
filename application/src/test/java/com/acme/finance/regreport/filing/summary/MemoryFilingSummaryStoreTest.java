package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingSummaryStore store = FilingSummaryStores.newMemoryFilingSummaryStore();
        FilingSummary item = FilingSummaries.newFilingSummary("code-349", "name-347");
        store.save(item);
        FilingSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
