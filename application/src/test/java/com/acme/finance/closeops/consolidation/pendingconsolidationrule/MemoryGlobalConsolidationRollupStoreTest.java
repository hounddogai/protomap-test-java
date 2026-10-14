package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalConsolidationRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalConsolidationRollupStore store = GlobalConsolidationRollupStores.newMemoryGlobalConsolidationRollupStore();
        GlobalConsolidationRollup item = GlobalConsolidationRollups.newGlobalConsolidationRollup("code-194", "title-918");
        store.save(item);
        GlobalConsolidationRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
