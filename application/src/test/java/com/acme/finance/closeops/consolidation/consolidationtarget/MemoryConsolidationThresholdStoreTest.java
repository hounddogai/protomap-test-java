package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationThresholdStore store = ConsolidationThresholdStores.newMemoryConsolidationThresholdStore();
        ConsolidationThreshold item = ConsolidationThresholds.newConsolidationThreshold("code-860", "title-596");
        store.save(item);
        ConsolidationThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
