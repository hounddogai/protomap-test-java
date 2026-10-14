package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveConsolidationTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveConsolidationTargetStore store = AdaptiveConsolidationTargetStores.newMemoryAdaptiveConsolidationTargetStore();
        AdaptiveConsolidationTarget item = AdaptiveConsolidationTargets.newAdaptiveConsolidationTarget("code-472", "name-41");
        store.save(item);
        AdaptiveConsolidationTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
