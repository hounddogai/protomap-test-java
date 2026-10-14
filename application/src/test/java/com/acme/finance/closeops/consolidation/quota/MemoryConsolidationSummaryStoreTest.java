package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationSummaryStore store = ConsolidationSummaryStores.newMemoryConsolidationSummaryStore();
        ConsolidationSummary item = ConsolidationSummaries.newConsolidationSummary("code-547", "label-969");
        store.save(item);
        ConsolidationSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
