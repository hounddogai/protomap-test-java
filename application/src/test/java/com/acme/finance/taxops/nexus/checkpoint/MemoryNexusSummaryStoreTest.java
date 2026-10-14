package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusSummaryStore store = NexusSummaryStores.newMemoryNexusSummaryStore();
        NexusSummary item = NexusSummaries.newNexusSummary("code-874", "name-860");
        store.save(item);
        NexusSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
