package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationAdjustmentStore store = ConsolidationAdjustmentStores.newMemoryConsolidationAdjustmentStore();
        ConsolidationAdjustment item = ConsolidationAdjustments.newConsolidationAdjustment("code-159", "title-76");
        store.save(item);
        ConsolidationAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
