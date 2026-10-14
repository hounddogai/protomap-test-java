package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackConsolidationRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackConsolidationRollupStore store = FallbackConsolidationRollupStores.newMemoryFallbackConsolidationRollupStore();
        FallbackConsolidationRollup item = FallbackConsolidationRollups.newFallbackConsolidationRollup("code-157", "title-302");
        store.save(item);
        FallbackConsolidationRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
