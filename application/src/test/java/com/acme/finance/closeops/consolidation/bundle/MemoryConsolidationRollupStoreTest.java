package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationRollupStore store = ConsolidationRollupStores.newMemoryConsolidationRollupStore();
        ConsolidationRollup item = ConsolidationRollups.newConsolidationRollup("code-792", "label-107");
        store.save(item);
        ConsolidationRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
